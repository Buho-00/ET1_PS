package com.hotel.pedido;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PedidoServiceTest {
    @Test
    void deberia_fallar_si_no_hay_stock() {

        PaymentService paymentMock = mock(PaymentService.class);
        StockService stockMock = mock(StockService.class);

        when(stockMock.hayStock()).thenReturn(false);

        PedidoService service = new PedidoService(paymentMock, stockMock);

        String resultado = service.procesarPedido("TARJETA");

        assertEquals("Sin stock", resultado);
    }

    @Test
    void deberia_fallar_si_tarjeta_no_es_valida() {

        PaymentService paymentMock = mock(PaymentService.class);
        StockService stockMock = mock(StockService.class);

        when(stockMock.hayStock()).thenReturn(true);
        when(paymentMock.validarTarjeta(anyString(), anyString(), anyString())).thenReturn(false);

        PedidoService service = new PedidoService(paymentMock, stockMock);

        String resultado = service.procesarPedido("TARJETA");

        assertEquals("Pago fallido", resultado);
    }

}