package com.hotel.pedido;

public class PedidoService {
    private PaymentService paymentService;
    private StockService stockService;

    public PedidoService(PaymentService paymentService, StockService stockService) {
        this.paymentService = paymentService;
        this.stockService = stockService;
    }

    public String procesarPedido(String metodoPago) {

        if (!stockService.hayStock()) {
            return "Sin stock";
        }

        if (metodoPago.equals("TARJETA")) {
            boolean valido = paymentService.validarTarjeta("1234567812345678", "12/30", "123");
            if (!valido) {
                return "Pago fallido";
            }
        }

        return "Pedido procesado";
    }
}
