package com.hotel.pedido;

public interface PaymentService {
    boolean validarTarjeta(String numero, String fecha, String cvv);
}
