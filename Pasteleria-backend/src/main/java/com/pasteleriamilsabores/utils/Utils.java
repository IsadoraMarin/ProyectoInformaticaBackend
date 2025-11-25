package com.pasteleriamilsabores.utils;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class Utils {

    public static String calcularDV(String rut_string) {
        int sum = 0;
        int mult = 2;
        int rut = Integer.parseInt(rut_string);
        while (rut > 0) {
            int d = rut % 10;
            sum += d * mult;
            rut /= 10;
            mult = (mult == 7) ? 2 : mult + 1;
        }

        int rem = 11 - (sum % 11);

        if (rem == 11) {
            return "0";
        } else if (rem == 10) {
            return "K";
        } else {
            return String.valueOf(rem);
        }
    }

    public static boolean isvalidName(String nombre) {
        String regex = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$";
        return nombre.matches(regex);
    }

    public static boolean isValidFec(LocalDate fecha) {
        LocalDate hoy = LocalDate.now();
        return !fecha.isAfter(hoy);
    }


    public static boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(regex);
    }

    public static boolean isValidPrice(int price) {
        if (price >= 10000) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isValidPost(String post) {
        String regex = "\\d+";
        return post.matches(regex);
    }

}
