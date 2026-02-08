package com.project.evaluacionjhonjimenez.ejercicios;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EjerciciosTest {

    @InjectMocks
    private Ejercicio1 ejercicio1;

    @InjectMocks
    private Ejercicio2 ejercicio2;

    @InjectMocks
    private Ejercicio3 ejercicio3;

    // ========== EJERCICIO 1 TESTS ==========
    @Test
    void givenMultipleOf3_whenObtenerResultado_thenReturnSOMOS() {
        assertEquals("SOMOS", ejercicio1.obtenerResultado(3));
        assertEquals("SOMOS", ejercicio1.obtenerResultado(6));
        assertEquals("SOMOS", ejercicio1.obtenerResultado(9));
    }

    @Test
    void givenMultipleOf5_whenObtenerResultado_thenReturnBA() {
        assertEquals("BA", ejercicio1.obtenerResultado(5));
        assertEquals("BA", ejercicio1.obtenerResultado(10));
        assertEquals("BA", ejercicio1.obtenerResultado(20));
    }

    @Test
    void givenMultipleOf3And5_whenObtenerResultado_thenReturnSOMOSBA() {
        assertEquals("SOMOS BA", ejercicio1.obtenerResultado(15));
        assertEquals("SOMOS BA", ejercicio1.obtenerResultado(30));
        assertEquals("SOMOS BA", ejercicio1.obtenerResultado(45));
    }

    @Test
    void givenNonMultiple_whenObtenerResultado_thenReturnNumber() {
        assertEquals("1", ejercicio1.obtenerResultado(1));
        assertEquals("2", ejercicio1.obtenerResultado(2));
        assertEquals("7", ejercicio1.obtenerResultado(7));
    }

    // ========== EJERCICIO 2 TESTS ==========
    @Test
    void givenValidAnagrams_whenSonAnagramas_thenReturnTrue() {
        assertTrue(ejercicio2.sonAnagramas("ACUERDO", "ECUADOR"));
        assertTrue(ejercicio2.sonAnagramas("AMOR", "ROMA"));
        assertTrue(ejercicio2.sonAnagramas("LISTEN", "SILENT"));
    }

    @Test
    void givenNonAnagrams_whenSonAnagramas_thenReturnFalse() {
        assertFalse(ejercicio2.sonAnagramas("HOLA", "MUNDO"));
        assertFalse(ejercicio2.sonAnagramas("JAVA", "PYTHON"));
    }

    @Test
    void givenAnagramsWithSpaces_whenSonAnagramas_thenReturnTrue() {
        assertTrue(ejercicio2.sonAnagramas("a gentleman", "elegant man"));
    }

    @Test
    void givenNullStrings_whenSonAnagramas_thenReturnFalse() {
        assertFalse(ejercicio2.sonAnagramas(null, "test"));
        assertFalse(ejercicio2.sonAnagramas("test", null));
        assertFalse(ejercicio2.sonAnagramas(null, null));
    }

    // ========== EJERCICIO 3 TESTS ==========
    @Test
    void givenValidArray_whenOrdenarMayorAMenor_thenReturnSortedArray() {
        int[] arreglo = {50, 5, 10, 36, 25, 85, 23, 65};
        int[] esperado = {85, 65, 50, 36, 25, 23, 10, 5};

        int[] resultado = ejercicio3.ordenarMayorAMenor(arreglo);

        assertArrayEquals(esperado, resultado);
    }

    @Test
    void givenNullArray_whenOrdenarMayorAMenor_thenReturnNull() {
        int[] resultado = ejercicio3.ordenarMayorAMenor(null);
        assertNull(resultado);
    }

    @Test
    void givenEmptyArray_whenOrdenarMayorAMenor_thenReturnEmptyArray() {
        int[] arreglo = {};
        int[] resultado = ejercicio3.ordenarMayorAMenor(arreglo);
        assertArrayEquals(arreglo, resultado);
    }
}