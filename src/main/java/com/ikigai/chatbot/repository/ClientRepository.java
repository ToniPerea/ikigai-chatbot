package com.ikigai.chatbot.repository;

import com.ikigai.chatbot.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<ClientEntity, UUID> {
    List<ClientEntity> findByNameContainingIgnoreCase(String name);
}
