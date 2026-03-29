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

    @Test
    void deberia_fallar_si_campos_estan_vacios() {
        String resultado = service.registrar("", "", "");
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void deberia_fallar_si_nombre_es_muy_corto() {
        String resultado = service.registrar("101", "Ana", "2026-12-01");
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void deberia_fallar_si_fecha_es_pasada() {
        String resultado = service.registrar("101", "Carlos", "2020-01-01");
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    void deberia_registrar_correctamente() {
        String resultado = service.registrar("101", "Carlos", "2026-12-01");
        assertEquals("El registro ha sido exitoso", resultado);
    }

    @Test
    void deberia_fallar_si_habitacion_no_tiene_tres_digitos() {
        String resultado = service.registrar("10", "Carlos", "2026-12-01");
        assertEquals("Ingrese una habitación valida", resultado);
    }
}