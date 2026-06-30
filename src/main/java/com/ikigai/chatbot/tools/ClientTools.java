package com.ikigai.chatbot.tools;

import com.ikigai.chatbot.dto.ClientDto;
import com.ikigai.chatbot.entity.ClientEntity;
import com.ikigai.chatbot.repository.ClientRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClientTools {

    private final ClientRepository clientRepository;

    public ClientTools(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Tool(description = "Busca clientes por nombre. Úsala cuando pregunten por un cliente específico, " +
        "su historial, preferencias o etiqueta (regular, vip, new, voucher).")
    public List<ClientDto> searchClients(String name) {
        return clientRepository.findByNameContainingIgnoreCase(name)
            .stream().map(this::toDto).toList();
    }

    @Tool(description = "Devuelve el total de clientes registrados en la base de datos.")
    public int getTotalClientsCount() {
        return (int) clientRepository.count();
    }

    @Tool(description = "Devuelve todos los clientes con etiqueta VIP.")
    public List<ClientDto> getVipClients() {
        return clientRepository.findAll().stream()
            .filter(c -> "vip".equals(c.getLabel()))
            .map(this::toDto).toList();
    }

    private ClientDto toDto(ClientEntity e) {
        return new ClientDto(
            e.getId().toString(),
            e.getName(),
            e.getPhone(),
            e.getEmail(),
            e.getPreferences(),
            e.getLabel()
        );
    }
}
