package com.comfe.tallerElectiva.utils;

public class StockValidator {

    public static boolean validarStockDisponible(int stockActual, int cantidadSolicitada) {
        return stockActual >= cantidadSolicitada && cantidadSolicitada > 0;
    }

    public static boolean esStockBajo(int stockActual, int stockMinimo) {
        return stockActual <= stockMinimo;
    }

    public static int calcularNuevoStock(int stockActual, int cantidadVendida) {
        return Math.max(0, stockActual - cantidadVendida);
    }

    public static String obtenerEstadoStock(int stockActual) {
        if (stockActual == 0) return "AGOTADO";
        if (stockActual <= 5) return "STOCK_BAJO";
        if (stockActual <= 15) return "STOCK_MEDIO";
        return "STOCK_ALTO";
    }
}