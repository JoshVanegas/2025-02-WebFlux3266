package com.comfe.tallerElectiva.utils;

public class CalculadoraImpuestos {

    private static final double IVA_COLOMBIA = 0.19; // 19%

    public static double calcularIVA(double subtotal) {
        return Math.round(subtotal * IVA_COLOMBIA * 100.0) / 100.0;
    }

    public static double calcularEnvio(double subtotal, String direccion) {
        if (direccion == null) return 10000;

        String direccionLower = direccion.toLowerCase();
        if (direccionLower.contains("bogota") || direccionLower.contains("bogotá") ||
                direccionLower.contains("medellin") || direccionLower.contains("cali")) {
            return 7000; // Envío a ciudades principales
        }
        return 15000; // Envío a otras ciudades
    }

    public static double calcularTotal(double subtotal, double impuestos, double envio) {
        return Math.round((subtotal + impuestos + envio) * 100.0) / 100.0;
    }
}