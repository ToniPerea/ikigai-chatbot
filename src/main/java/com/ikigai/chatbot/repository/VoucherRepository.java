package com.ikigai.chatbot.repository;

import com.ikigai.chatbot.entity.VoucherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VoucherRepository extends JpaRepository<VoucherEntity, UUID> {
    List<VoucherEntity> findByStatus(String status);
    Optional<VoucherEntity> findByCode(String code);
}
