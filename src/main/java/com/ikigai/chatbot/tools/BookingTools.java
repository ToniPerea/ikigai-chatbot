package com.ikigai.chatbot.tools;

import com.ikigai.chatbot.dto.BookingDto;
import com.ikigai.chatbot.entity.BookingEntity;
import com.ikigai.chatbot.repository.BookingRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class BookingTools {

    private final BookingRepository bookingRepository;

    public BookingTools(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Tool(description = "Devuelve las reservas de hoy ordenadas por hora. " +
        "Úsala cuando pregunten por la agenda del día, citas de hoy o reservas actuales.")
    public List<BookingDto> getTodayBookings() {
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = LocalDate.now().plusDays(1).atStartOfDay();
        return bookingRepository.findByStartsAtBetween(start, end)
            .stream().map(this::toDto).toList();
    }

    @Tool(description = "Busca reservas por nombre de cliente. " +
        "Úsala cuando pregunten por las citas de una persona específica.")
    public List<BookingDto> getBookingsByClient(String clientName) {
        return bookingRepository.findByClientNameContainingIgnoreCase(clientName)
            .stream().map(this::toDto).toList();
    }

    @Tool(description = "Devuelve el total de reservas registradas.")
    public int getTotalBookingsCount() {
        return (int) bookingRepository.count();
    }

    private BookingDto toDto(BookingEntity e) {
        return new BookingDto(
            e.getId().toString(),
            e.getClientName(),
            e.getPhone(),
            e.getServiceName(),
            e.getStartsAt() != null ? e.getStartsAt().toString() : null,
            e.getNotes(),
            e.getSource()
        );
    }
}
