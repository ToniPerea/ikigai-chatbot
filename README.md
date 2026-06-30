# ikigai-chatbot

Asistente de IA interno para **Ikigai Centro de Masajes**. API REST que responde preguntas en lenguaje natural sobre reservas, clientes, bonos y servicios, consultando directamente la base de datos de producción.

## Stack

- **Java 21** + **Spring Boot 3.3.5**
- **Spring AI 1.0.0** — abstracción sobre el modelo de lenguaje
- **Ollama** — LLM local (`llama3.1:8b` por defecto, sin coste de API)
- **PostgreSQL** — conecta a la misma base de datos Supabase del dashboard

## Cómo funciona

El chatbot expone un único endpoint `POST /api/chat` que recibe el mensaje del usuario junto con el historial de la conversación. Spring AI construye el prompt con un **system prompt** en español y cuatro **tools** que el modelo puede invocar para consultar la base de datos en tiempo real:

| Tool | Qué hace |
|------|----------|
| `BookingTools` | Reservas de hoy, reservas por cliente, total de reservas |
| `ClientTools` | Búsqueda de clientes por nombre |
| `VoucherTools` | Estado de bonos, búsqueda por código |
| `MassageServiceTools` | Lista de servicios disponibles |

El modelo decide qué tools llamar, ejecuta las consultas y sintetiza la respuesta en lenguaje natural.

Además hay un `GET /api/health` que el dashboard Angular usa para detectar si el chatbot está disponible y mostrar u ocultar el acceso en la barra lateral.

## Requisitos previos

- **Java 21**
- **Maven 3.9+**
- **Ollama** corriendo localmente con el modelo `llama3.1:8b`:
  ```bash
  ollama serve
  ollama pull llama3.1:8b
  ```
- Acceso a la base de datos PostgreSQL de Supabase (ver configuración)

## Configuración

Todas las credenciales van por variables de entorno. Crea un archivo `src/main/resources/application-local.yml` (ignorado por git) con tus valores:

```yaml
# src/main/resources/application-local.yml  ← ignorado por git
spring:
  datasource:
    url: jdbc:postgresql://<supabase-host>:5432/postgres
    username: postgres
    password: <tu-contraseña-supabase>
```

O bien exporta las variables antes de arrancar:

```bash
export SUPABASE_DB_URL=jdbc:postgresql://<supabase-host>:5432/postgres
export SUPABASE_DB_USER=postgres
export SUPABASE_DB_PASSWORD=<tu-contraseña>
```

## Arrancar en local

```bash
# Con Maven Wrapper (recomendado)
./mvnw spring-boot:run -Dspring.profiles.active=local

# O con Maven instalado
mvn spring-boot:run -Dspring.profiles.active=local
```

El servidor arranca en `http://localhost:8080`.

## API

### `POST /api/chat`

```json
// Request
{
  "message": "¿Cuántas reservas hay hoy?",
  "history": [
    { "role": "user",      "content": "Hola" },
    { "role": "assistant", "content": "Hola, ¿en qué puedo ayudarte?" }
  ]
}

// Response
{
  "answer": "Hoy hay 4 reservas programadas. La primera es a las 10:00 con María García para un masaje relajante..."
}
```

### `GET /api/health`

Devuelve `200 OK` si el servidor está activo. El dashboard lo usa para decidir si mostrar el acceso al asistente.

## Tests

```bash
mvn test
```

Los tests cubren el controller de chat, el health check y las booking tools.

## Estructura del proyecto

```
src/main/java/com/ikigai/chatbot/
  config/
    ChatConfig.java          # ChatClient bean + system prompt + tools
    CorsConfig.java          # CORS para http://localhost:4200
  controller/
    ChatController.java      # POST /api/chat
    HealthController.java    # GET /api/health
  service/
    ChatService.java         # Orquesta historial + llamada al LLM
  tools/                     # Spring AI @Tool — consultas a la BD
    BookingTools.java
    ClientTools.java
    VoucherTools.java
    MassageServiceTools.java
  entity/                    # JPA entities (read-only, ddl-auto: none)
  repository/                # Spring Data JPA repositories
  dto/                       # DTOs para serializar resultados de tools
  model/                     # ChatRequest / ChatResponse / ChatMessage
```

## Integración con el dashboard Angular

El dashboard en `ikigai-dashboard` se conecta a este servicio vía proxy (`/api/*` → `http://localhost:8080`). Para que el asistente aparezca en la barra lateral, este servidor debe estar corriendo antes de arrancar el dashboard.

## Cambiar de modelo

Edita `application.yml`:

```yaml
spring:
  ai:
    ollama:
      chat:
        model: llama3.2:3b   # modelo más ligero
        options:
          temperature: 0.2
```

Cualquier modelo disponible en Ollama funciona sin cambiar código.
