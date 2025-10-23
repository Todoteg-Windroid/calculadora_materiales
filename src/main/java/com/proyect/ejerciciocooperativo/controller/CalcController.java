package com.proyect.ejerciciocooperativo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proyect.ejerciciocooperativo.service.CalcService;

/**
 * Controlador REST que expone los endpoints para la calculadora de materiales.
 * Diseño sencillo y comentado para que un compañero con poco conocimiento pueda
 * entender cada bloque. No se usan DTOs por pedido del usuario: los parámetros se
 * pasan como query params y las respuestas son Map<String,Object> que Spring convierte
 * automáticamente a JSON.
 */
@RestController
@RequestMapping("/api/calculadora")
public class CalcController {

    //Inyección del servicio que contiene la lógica de los cálculos.
    private final CalcService calcService;

    @Autowired
    public CalcController(CalcService calcService) {
        this.calcService = calcService;
    }

    //Endpoint para calcular muro.
    //Ejemplo de uso: GET /api/calculadora/muro?espesor=30&largo=5&alto=2.5
    @GetMapping("/muro")
    public ResponseEntity<?> calcularMuro(
            @RequestParam(name = "espesor") int espesorCm,
            @RequestParam(name = "largo") double largo,
            @RequestParam(name = "alto") double alto) {

        //Validaciones simples: valores positivos y espesor válido
        if (largo <= 0 || alto <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Largo y alto deben ser mayores que 0"));
        }
        if (espesorCm != 20 && espesorCm != 30) {
            return ResponseEntity.badRequest().body(Map.of("error", "Espesor inválido: usar 20 o 30 (cm)"));
        }

        Map<String, Object> resultado = calcService.calcularMuro(espesorCm, largo, alto);
        return ResponseEntity.ok(resultado);
    }

    //Endpoint para calcular viga.
    //Ejemplo: GET /api/calculadora/viga?largo=4
    @GetMapping("/viga")
    public ResponseEntity<?> calcularViga(@RequestParam(name = "largo") double largo) {
        if (largo <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Largo debe ser mayor que 0"));
        }
        return ResponseEntity.ok(calcService.calcularViga(largo));
    }

    //Endpoint para calcular columna.
    //Ejemplo: GET /api/calculadora/columna?largo=3
    @GetMapping("/columna")
    public ResponseEntity<?> calcularColumna(@RequestParam(name = "largo") double largo) {
        if (largo <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Largo debe ser mayor que 0"));
        }
        return ResponseEntity.ok(calcService.calcularColumna(largo));
    }

    //Endpoint para calcular contrapiso (espesor en metros).
    //Ejemplo: GET /api/calculadora/contrapiso?espesor=0.1&ancho=2&largo=3
    @GetMapping("/contrapiso")
    public ResponseEntity<?> calcularContrapiso(
            @RequestParam(name = "espesor") double espesor,
            @RequestParam(name = "ancho") double ancho,
            @RequestParam(name = "largo") double largo) {
        if (espesor <= 0 || ancho <= 0 || largo <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Espesor, ancho y largo deben ser mayores que 0"));
        }
        return ResponseEntity.ok(calcService.calcularContrapiso(espesor, ancho, largo));
    }

    //Endpoint para calcular techo. Espesor en metros.
    //Ejemplo: GET /api/calculadora/techo?espesor=0.08&ancho=4&largo=5
    @GetMapping("/techo")
    public ResponseEntity<?> calcularTecho(
            @RequestParam(name = "espesor") double espesor,
            @RequestParam(name = "ancho") double ancho,
            @RequestParam(name = "largo") double largo) {
        if (espesor <= 0 || ancho <= 0 || largo <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Espesor, ancho y largo deben ser mayores que 0"));
        }
        return ResponseEntity.ok(calcService.calcularTecho(espesor, ancho, largo));
    }

    //Endpoint para calcular pisos: devuelve superficie y superficie con 10% extra.
    //Ejemplo: GET /api/calculadora/pisos?ancho=3&largo=4
    @GetMapping("/pisos")
    public ResponseEntity<?> calcularPisos(
            @RequestParam(name = "ancho") double ancho,
            @RequestParam(name = "largo") double largo) {
        if (ancho <= 0 || largo <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Ancho y largo deben ser mayores que 0"));
        }
        return ResponseEntity.ok(calcService.calcularPisos(ancho, largo));
    }

    //Endpoint para calcular pintura: superficie en m2
    //Ejemplo: GET /api/calculadora/pintura?superficie=30
    @GetMapping("/pintura")
    public ResponseEntity<?> calcularPintura(@RequestParam(name = "superficie") double superficie) {
        if (superficie <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Superficie debe ser mayor que 0"));
        }
        return ResponseEntity.ok(calcService.calcularPintura(superficie));
    }

    //Endpoint para calcular iluminación mínima: superficie * 0.20
    //Ejemplo: GET /api/calculadora/iluminacion?superficie=20
    @GetMapping("/iluminacion")
    public ResponseEntity<?> calcularIluminacion(@RequestParam(name = "superficie") double superficie) {
        if (superficie <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Superficie debe ser mayor que 0"));
        }
        return ResponseEntity.ok(calcService.calcularIluminacion(superficie));
    }

    //Eliminar después
    //Endpoint que devuelve el menú simple (opcional) para referencia rápida.
    @GetMapping("/menu")
    public ResponseEntity<?> menu() {
        return new ResponseEntity<>(Map.of(
                "1", "Calcular muro",
                "2", "Calcular viga",
                "3", "Calcular columnas",
                "4", "Calcular contrapisos",
                "5", "Calcular techo",
                "6", "Calcular pisos",
                "7", "Calcular pintura",
                "8", "Calcular iluminacion",
                "9", "Salir (no aplica en API)"), HttpStatus.OK);
    }
}

