package com.ikigai.chatbot.repository;

import com.ikigai.chatbot.entity.MassageServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MassageServiceRepository extends JpaRepository<MassageServiceEntity, UUID> {
    List<MassageServiceEntity> findByActiveTrue();
}
