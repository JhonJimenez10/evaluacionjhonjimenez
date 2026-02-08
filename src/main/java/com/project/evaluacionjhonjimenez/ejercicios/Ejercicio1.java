package com.project.evaluacionjhonjimenez.ejercicios;

import org.springframework.stereotype.Component;

@Component
public class Ejercicio1 {

    public void ejecutar() {
        System.out.println("\n=== EJERCICIO 1: SOMOS BA ===");
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("SOMOS BA");
            } else if (i % 3 == 0) {
                System.out.println("SOMOS");
            } else if (i % 5 == 0) {
                System.out.println("BA");
            } else {
                System.out.println(i);
            }
        }
    }

    public String obtenerResultado(int numero) {
        if (numero % 3 == 0 && numero % 5 == 0) {
            return "SOMOS BA";
        } else if (numero % 3 == 0) {
            return "SOMOS";
        } else if (numero % 5 == 0) {
            return "BA";
        }
        return String.valueOf(numero);
    }
}