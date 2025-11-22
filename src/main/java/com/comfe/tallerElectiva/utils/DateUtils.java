package com.comfe.tallerElectiva.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String fechaActual() {
        return LocalDate.now().format(formatter);
    }

    public static boolean esFechaValida(String fecha) {
        try {
            LocalDate.parse(fecha, formatter);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean esFechaFutura(String fecha) {
        try {
            LocalDate fechaParam = LocalDate.parse(fecha, formatter);
            return fechaParam.isAfter(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }
}