package com.ikigai.chatbot.tools;

import com.ikigai.chatbot.dto.VoucherDto;
import com.ikigai.chatbot.entity.VoucherEntity;
import com.ikigai.chatbot.repository.VoucherRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VoucherTools {

    private final VoucherRepository voucherRepository;

    public VoucherTools(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Tool(description = "Devuelve todos los bonos regalo activos (no canjeados ni expirados). " +
        "Úsala cuando pregunten por bonos pendientes, vouchers activos o bonos sin canjear.")
    public List<VoucherDto> getActiveVouchers() {
        return voucherRepository.findByStatus("active")
            .stream().map(this::toDto).toList();
    }

    @Tool(description = "Busca un bono regalo por su código único.")
    public VoucherDto getVoucherByCode(String code) {
        return voucherRepository.findByCode(code)
            .map(this::toDto)
            .orElse(null);
    }

    @Tool(description = "Devuelve el total de bonos por estado. " +
        "Estado puede ser: active, redeemed, expired.")
    public long countVouchersByStatus(String status) {
        return voucherRepository.findByStatus(status).size();
    }

    private VoucherDto toDto(VoucherEntity e) {
        return new VoucherDto(
            e.getId().toString(),
            e.getCode(),
            e.getServiceName(),
            e.getPrice() != null ? e.getPrice().toString() + "€" : null,
            e.getRecipientName(),
            e.getStatus(),
            e.getExpiresAt()
        );
    }
}
