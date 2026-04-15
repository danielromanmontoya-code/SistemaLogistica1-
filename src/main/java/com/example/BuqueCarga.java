package com.example;

public class BuqueCarga extends Transporte {
    private String puertoDestino;

    // Constructor
    public BuqueCarga(String id, String tipo, double precio, int capacidadCarga, 
                      int distanciaRecorrida, String puertoDestino) {
        super(id, tipo, precio, capacidadCarga, distanciaRecorrida);
        this.puertoDestino = puertoDestino;
    }

    // Getters
    public String getPuertoDestino() {
        return puertoDestino;
    }

    // Setters
    public void setPuertoDestino(String puertoDestino) {
        this.puertoDestino = puertoDestino;
    }

    @Override
    public String toString() {
        return super.toString() + " - BuqueCarga{" +
                "puertoDestino='" + puertoDestino + '\'' +
                '}';
    }
}
