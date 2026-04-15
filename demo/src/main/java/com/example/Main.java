package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== SISTEMA DE LOGÍSTICA LOGTECH 2.0 ==========\n");

        // 1. Crear instancia de Transporte base
        System.out.println("1. CREANDO TRANSPORTES:\n");
        
        Transporte transporte1 = new Transporte("T-001", "Transporte Estándar", 100.0, 50, 1000);
        System.out.println("Transporte base creado:");
        System.out.println(transporte1);
        System.out.println();

        // 2. Crear instancia de CamionDeReparto
        CamionDeReparto camion = new CamionDeReparto(
            "C-001", 
            "Camión de Reparto", 
            150.50, 
            100, 
            5000, 
            "Ruta Centro - Sur"
        );
        System.out.println("Camión de Reparto creado:");
        System.out.println(camion);
        System.out.println("Ruta: " + camion.getRuta());
        System.out.println();

        // 3. Crear instancia de BuqueCarga
        BuqueCarga buque = new BuqueCarga(
            "B-001", 
            "Buque de Carga", 
            500.00, 
            1000, 
            50000, 
            "Puerto de Valparaíso"
        );
        System.out.println("Buque de Carga creado:");
        System.out.println(buque);
        System.out.println("Puerto Destino: " + buque.getPuertoDestino());
        System.out.println();

        // 4. Demostración de Setters con Lógica
        System.out.println("2. PRUEBA DE SETTERS CON VALIDACIONES:\n");
        
        System.out.println("Intentando asignar precio negativo a camión:");
        camion.setPrecio(-50); // Debe mostrar error
        System.out.println("Precio actual del camión: $" + camion.getPrecio());
        System.out.println();

        // 5. Asignar precio válido
        System.out.println("Asignando precio válido:");
        camion.setPrecio(200.0);
        System.out.println("Precio actualizado: $" + camion.getPrecio());
        System.out.println();

        // 6. Cálculo de Capacidad de Carga
        System.out.println("3. CÁLCULO DE CAPACIDAD POR DISTANCIA:\n");
        camion.setCapacidadCarga(1);
        System.out.println("Distancia recorrida: " + camion.getDistanciaRecorrida() + "m");
        System.out.println("Capacidad de carga calculada: " + camion.getCapacidadCarga() + " unidades");
        System.out.println();

        // 7. Rotación de Contenedible
        System.out.println("4. ROTACIÓN DE CONTENEDIBLE:\n");
        int rotacionCamion = camion.calcularRotacionContenedible();
        System.out.println("Rotación del camión (cada 100m): " + rotacionCamion + " unidades");
        
        int rotacionBuque = buque.calcularRotacionContenedible();
        System.out.println("Rotación del buque (cada 100m): " + rotacionBuque + " unidades");
        System.out.println();

        // 8. Demostración de Polimorfismo
        System.out.println("5. DEMOSTRACIÓN DE POLIMORFISMO:\n");

        Transporte[] flota = {transporte1, camion, buque};

        System.out.println("Información de toda la flota:");
        for (Transporte t : flota) {
            System.out.println("- " + t.getTipo() + " (ID: " + t.getId() + ")");
            System.out.println("  Precio: $" + t.getPrecio());
            System.out.println("  " + t.getAtributos());
            System.out.println();
        }

        System.out.println("========== FIN DEL PROGRAMA ==========");
    }
}