package com.ikigai.chatbot.tools;

import com.ikigai.chatbot.entity.BookingEntity;
import com.ikigai.chatbot.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BookingToolsTest {

    private BookingRepository bookingRepository;
    private BookingTools tools;

    @BeforeEach
    void setUp() {
        bookingRepository = mock(BookingRepository.class);
        tools = new BookingTools(bookingRepository);
    }

    @Test
    void getTodayBookings_mapsEntityToDto() {
        var entity = new BookingEntity();
        entity.setId(UUID.fromString("11111111-1111-1111-1111-111111111111"));
        entity.setClientName("María García");
        entity.setPhone("612345678");
        entity.setServiceName("Masaje Relajante");
        entity.setStartsAt(LocalDate.now().atTime(10, 0));
        entity.setNotes("Sin gluten");
        entity.setSource("whatsapp");

        when(bookingRepository.findByStartsAtBetween(any(), any())).thenReturn(List.of(entity));

        var result = tools.getTodayBookings();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).clientName()).isEqualTo("María García");
        assertThat(result.get(0).serviceName()).isEqualTo("Masaje Relajante");
    }

    @Test
    void getTodayBookings_returnsEmptyWhenNoBookings() {
        when(bookingRepository.findByStartsAtBetween(any(), any())).thenReturn(List.of());

        var result = tools.getTodayBookings();

        assertThat(result).isEmpty();
    }

    @Test
    void getBookingsByClient_filtersbyName() {
        var entity = new BookingEntity();
        entity.setId(UUID.randomUUID());
        entity.setClientName("Ana López");
        entity.setStartsAt(LocalDateTime.now());
        entity.setServiceName("Masaje Deportivo");
        entity.setPhone("600000000");
        entity.setNotes("");
        entity.setSource("manual");

        when(bookingRepository.findByClientNameContainingIgnoreCase("ana")).thenReturn(List.of(entity));

        var result = tools.getBookingsByClient("ana");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).clientName()).isEqualTo("Ana López");
    }
}
