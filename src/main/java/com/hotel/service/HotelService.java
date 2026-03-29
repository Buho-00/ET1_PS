package com.hotel.service;

public class HotelService {

    public String registrar(String habitacion, String nombre, String fecha) {

        if (habitacion.isEmpty() || nombre.isEmpty() || fecha.isEmpty()) {
            return "Debe ingresar los datos requeridos";
        }

        if (!habitacion.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        if (!nombre.matches("[a-zA-Z]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        return "";
    }
}