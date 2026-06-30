package com.ikigai.chatbot.tools;

import com.ikigai.chatbot.dto.MassageServiceDto;
import com.ikigai.chatbot.entity.MassageServiceEntity;
import com.ikigai.chatbot.repository.MassageServiceRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MassageServiceTools {

    private final MassageServiceRepository massageServiceRepository;

    public MassageServiceTools(MassageServiceRepository massageServiceRepository) {
        this.massageServiceRepository = massageServiceRepository;
    }

    @Tool(description = "Devuelve todos los servicios de masaje activos con duración y precio. " +
        "Úsala cuando pregunten por la carta de servicios, precios o qué ofrece el centro.")
    public List<MassageServiceDto> getActiveServices() {
        return massageServiceRepository.findByActiveTrue()
            .stream().map(this::toDto).toList();
    }

    @Tool(description = "Devuelve todos los servicios, incluyendo los inactivos.")
    public List<MassageServiceDto> getAllServices() {
        return massageServiceRepository.findAll()
            .stream().map(this::toDto).toList();
    }

    private MassageServiceDto toDto(MassageServiceEntity e) {
        return new MassageServiceDto(
            e.getId().toString(),
            e.getName(),
            e.getDescription(),
            e.getDuration(),
            e.getPrice() != null ? e.getPrice().toString() + "€" : null,
            Boolean.TRUE.equals(e.getActive())
        );
    }
}
