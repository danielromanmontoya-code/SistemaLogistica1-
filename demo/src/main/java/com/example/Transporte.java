package com.example;

public class Transporte {
    protected String id;
    protected String tipo;
    protected double precio;
    protected int capacidadCarga;
    protected int distanciaRecorrida;

    // Constructor
    public Transporte(String id, String tipo, double precio, int capacidadCarga, int distanciaRecorrida) {
        this.id = id;
        this.tipo = tipo;
        this.precio = (precio < 0) ? 0 : precio;
        this.capacidadCarga = capacidadCarga;
        this.distanciaRecorrida = distanciaRecorrida;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public int getDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    // Setters con lógica
    public void setPrecio(double precio) {
        if (precio < 0) {
            System.out.println("Error: El precio no puede ser negativo. Implique un mensaje de error y no asignar el valor.");
        } else {
            this.precio = precio;
        }
    }

    public void setCapacidadCarga(int unidadesContenedible) {
        // 1 unidad de contenedible por cada 1000m recorrido
        this.capacidadCarga = (distanciaRecorrida / 1000) * unidadesContenedible;
    }

    // Métodos
    public String getAtributos() {
        return "1 unidad de contenedible por cada 1000m recorrido";
    }

    public int calcularRotacionContenedible() {
        // 1 unidad de contenedible por cada 100m recorrido
        return distanciaRecorrida / 100;
    }

    @Override
    public String toString() {
        return "Transporte [id=" + id + ", tipo=" + tipo + ", precio=" + precio + 
               ", capacidadCarga=" + capacidadCarga + ", distanciaRecorrida=" + distanciaRecorrida + "]";
    }
}
