package com.example;

public class CamionDeReparto extends Transporte {
    private String ruta;

    // Constructor
    public CamionDeReparto(String id, String tipo, double precio, int capacidadCarga, 
                           int distanciaRecorrida, String ruta) {
        super(id, tipo, precio, capacidadCarga, distanciaRecorrida);
        this.ruta = ruta;
    }

    // Getters
    public String getRuta() {
        return ruta;
    }

    // Setters
    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    @Override
    public String toString() {
        return super.toString() + " - CamionDeReparto{" +
                "ruta='" + ruta + '\'' +
                '}';
    }
}
