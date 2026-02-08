package com.project.evaluacionjhonjimenez.ejercicios;

import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
public class Ejercicio2 {

    public boolean sonAnagramas(String palabra1, String palabra2) {
        if (palabra1 == null || palabra2 == null) {
            return false;
        }

        String str1 = palabra1.toUpperCase().replaceAll("\\s", "");
        String str2 = palabra2.toUpperCase().replaceAll("\\s", "");

        if (str1.length() != str2.length()) {
            return false;
        }

        char[] array1 = str1.toCharArray();
        char[] array2 = str2.toCharArray();

        Arrays.sort(array1);
        Arrays.sort(array2);

        return Arrays.equals(array1, array2);
    }

    public void ejecutar() {
        System.out.println("\n=== EJERCICIO 2: ANAGRAMAS ===");

        String palabra1 = "ACUERDO";
        String palabra2 = "ECUADOR";

        boolean resultado = sonAnagramas(palabra1, palabra2);

        System.out.println("¿'" + palabra1 + "' y '" + palabra2 + "' son anagramas? " + resultado);
        System.out.println("¿'AMOR' y 'ROMA' son anagramas? " + sonAnagramas("AMOR", "ROMA"));
        System.out.println("¿'HOLA' y 'MUNDO' son anagramas? " + sonAnagramas("HOLA", "MUNDO"));
    }
}