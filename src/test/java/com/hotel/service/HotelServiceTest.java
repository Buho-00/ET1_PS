package com.hotel.service;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HotelServiceTest {

    HotelService service = new HotelService();

    @Test
    void deberia_fallar_si_habitacion_es_invalida() {
        String resultado = service.registrar("401", "Juan", "2026-12-01");
        assertEquals("Ingrese una habitación valida", resultado);
    }
}