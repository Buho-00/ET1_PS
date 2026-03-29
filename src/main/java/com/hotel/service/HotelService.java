package com.hotel.service;

public class HotelService
{
    public String registrar(String habitacion, String nombre, String fecha) {

        if (!habitacion.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return ""; //Aquí probamos.

    }
}
