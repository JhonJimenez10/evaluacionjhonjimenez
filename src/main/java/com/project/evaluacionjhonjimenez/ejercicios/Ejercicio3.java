package com.project.evaluacionjhonjimenez.ejercicios;

import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
public class Ejercicio3 {

    public int[] ordenarMayorAMenor(int[] arreglo) {
        if (arreglo == null || arreglo.length == 0) {
            return arreglo;
        }

        int[] resultado = Arrays.copyOf(arreglo, arreglo.length);
        Arrays.sort(resultado);

        int inicio = 0;
        int fin = resultado.length - 1;

        while (inicio < fin) {
            int temp = resultado[inicio];
            resultado[inicio] = resultado[fin];
            resultado[fin] = temp;
            inicio++;
            fin--;
        }

        return resultado;
    }

    public void ejecutar() {
        System.out.println("\n=== EJERCICIO 3: ORDENAR ARREGLO ===");

        int[] arreglo = {50, 5, 10, 36, 25, 85, 23, 65};

        System.out.println("Arreglo original: " + Arrays.toString(arreglo));

        int[] arregloOrdenado = ordenarMayorAMenor(arreglo);

        System.out.println("Arreglo ordenado (mayor a menor): " + Arrays.toString(arregloOrdenado));
    }
}