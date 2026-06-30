package com.ikigai.chatbot.repository;

import com.ikigai.chatbot.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<BookingEntity, UUID> {

    @Query("SELECT b FROM BookingEntity b WHERE b.startsAt >= :from AND b.startsAt < :to ORDER BY b.startsAt")
    List<BookingEntity> findByStartsAtBetween(
        @Param("from") LocalDateTime from,
        @Param("to") LocalDateTime to
    );

    List<BookingEntity> findByClientNameContainingIgnoreCase(String name);
}
