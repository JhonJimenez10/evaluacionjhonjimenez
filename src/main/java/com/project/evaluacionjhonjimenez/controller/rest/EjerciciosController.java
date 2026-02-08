package com.project.evaluacionjhonjimenez.controller.rest;

import com.project.evaluacionjhonjimenez.ejercicios.Ejercicio1;
import com.project.evaluacionjhonjimenez.ejercicios.Ejercicio2;
import com.project.evaluacionjhonjimenez.ejercicios.Ejercicio3;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ejercicios")
public class EjerciciosController {

    private final Ejercicio1 ejercicio1;
    private final Ejercicio2 ejercicio2;
    private final Ejercicio3 ejercicio3;

    public EjerciciosController(Ejercicio1 ejercicio1, Ejercicio2 ejercicio2, Ejercicio3 ejercicio3) {
        this.ejercicio1 = ejercicio1;
        this.ejercicio2 = ejercicio2;
        this.ejercicio3 = ejercicio3;
    }

    @GetMapping("/1")
    public ResponseEntity<Map<String, Object>> ejecutarEjercicio1() {
        List<String> resultados = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            resultados.add(ejercicio1.obtenerResultado(i));
        }

        Map<String, Object> response = new HashMap<>();
        response.put("ejercicio", "Ejercicio 1: SOMOS BA");
        response.put("descripcion", "Números del 1 al 100. Múltiplos de 3='SOMOS', múltiplos de 5='BA', múltiplos de 3 y 5='SOMOS BA'");
        response.put("resultados", resultados);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/2")
    public ResponseEntity<Map<String, Object>> ejecutarEjercicio2(
            @RequestParam(defaultValue = "ACUERDO") String palabra1,
            @RequestParam(defaultValue = "ECUADOR") String palabra2) {

        boolean sonAnagramas = ejercicio2.sonAnagramas(palabra1, palabra2);

        Map<String, Object> response = new HashMap<>();
        response.put("ejercicio", "Ejercicio 2: Anagramas");
        response.put("palabra1", palabra1);
        response.put("palabra2", palabra2);
        response.put("sonAnagramas", sonAnagramas);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/3")
    public ResponseEntity<Map<String, Object>> ejecutarEjercicio3() {
        int[] arregloOriginal = {50, 5, 10, 36, 25, 85, 23, 65};
        int[] arregloOrdenado = ejercicio3.ordenarMayorAMenor(arregloOriginal);

        Map<String, Object> response = new HashMap<>();
        response.put("ejercicio", "Ejercicio 3: Ordenar arreglo de mayor a menor");
        response.put("arregloOriginal", arregloOriginal);
        response.put("arregloOrdenado", arregloOrdenado);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/todos")
    public ResponseEntity<Map<String, String>> ejecutarTodos() {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Ejercicios ejecutados");
        response.put("ejercicio1", "/api/ejercicios/1");
        response.put("ejercicio2", "/api/ejercicios/2?palabra1=ACUERDO&palabra2=ECUADOR");
        response.put("ejercicio3", "/api/ejercicios/3");

        return ResponseEntity.ok(response);
    }
}