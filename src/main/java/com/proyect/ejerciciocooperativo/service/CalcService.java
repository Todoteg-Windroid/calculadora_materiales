package com.proyect.ejerciciocooperativo.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class CalcService {

    //-----Utilidades básicas privadas-----
    //Calcula superficie en m2 (largo * alto).
    private double calcularSuperficie(double largo, double alto) {
        return largo * alto;
    }

    /** Calcula volumen en m3 (largo * ancho * espesor). Espesor se espera en metros. */
    private double calcularVolumen(double largo, double ancho, double espesor) {
        return largo * ancho * espesor;
    }

    //-----Métodos públicos para cada subprograma----

    /**
     * Calcula materiales para un muro.
     * @param espesorCm espesor en centímetros (20 o 30)
     * @param largo en metros
     * @param alto en metros
     * @return mapa con superficie y cantidades de materiales
     */
    public Map<String, Object> calcularMuro(int espesorCm, double largo, double alto) {
        Map<String, Object> res = new HashMap<>();
        double superficie = calcularSuperficie(largo, alto);
        res.put("superficie_m2", superficie);

        if (espesorCm == 30) {
            //por m2
            res.put("cemento_kg", round(superficie * 15.2));
            res.put("arena_m3", round(superficie * 0.115));
            res.put("ladrillos", (int) Math.ceil(superficie * 120));
            res.put("espesor_cm", 30);
        } else if (espesorCm == 20) {
            res.put("cemento_kg", round(superficie * 10.9));
            res.put("arena_m3", round(superficie * 0.09));
            res.put("ladrillos", (int) Math.ceil(superficie * 90));
            res.put("espesor_cm", 20);
        } else {
            res.put("error", "Espesor inválido: usar 20 o 30 (cm)");
        }

        return res;
    }

    /**
     * Calcula materiales para una viga.
     * Por metro lineal: 9 kg cemento, 0.02 m3 arena, 0.02 m3 piedra, 4 m hierro #8, 3 m hierro #4
     */
    public Map<String, Object> calcularViga(double largo) {
        Map<String, Object> res = new HashMap<>();
        res.put("largo_m", round(largo));
        res.put("cemento_kg", round(largo * 9.0));
        res.put("arena_m3", round(largo * 0.02));
        res.put("piedra_m3", round(largo * 0.02));
        res.put("hierro_m8_m", round(largo * 4.0));
        res.put("hierro_m4_m", round(largo * 3.0));
        return res;
    }

    /**
     * Calcula materiales para una columna.
     * Por metro lineal: 7.5 kg cemento, 0.016 m3 arena, 0.016 m3 piedra, 6 m hierro #10, 3 m hierro #4
     */
    public Map<String, Object> calcularColumna(double largo) {
        Map<String, Object> res = new HashMap<>();
        res.put("largo_m", round(largo));
        res.put("cemento_kg", round(largo * 7.5));
        res.put("arena_m3", round(largo * 0.016));
        res.put("piedra_m3", round(largo * 0.016));
        res.put("hierro_m10_m", round(largo * 6.0));
        res.put("hierro_m4_m", round(largo * 3.0));
        return res;
    }

    /**
     * Calcula materiales para contrapiso.
     * Se pide espesor (m), ancho (m) y largo (m). Por m3: 105 kg cemento, 0.45 m3 arena, 0.9 m3 piedra.
     */
    public Map<String, Object> calcularContrapiso(double espesor, double ancho, double largo) {
        Map<String, Object> res = new HashMap<>();
        double volumen = calcularVolumen(largo, ancho, espesor);
        res.put("volumen_m3", round(volumen));
        res.put("cemento_kg", round(volumen * 105.0));
        res.put("arena_m3", round(volumen * 0.45));
        res.put("piedra_m3", round(volumen * 0.9));
        return res;
    }

    /**
     * Calcula materiales para techo.
     * Se pide espesor (m), ancho (m) y largo (m). Nota: el enunciado da consumo por m2, así que
     * usamos la superficie (ancho * largo) como base.
     */
    public Map<String, Object> calcularTecho(double espesor, double ancho, double largo) {
        Map<String, Object> res = new HashMap<>();
        double superficie = calcularSuperficie(largo, ancho);
        res.put("superficie_m2", round(superficie));
        res.put("espesor_m", round(espesor));
        res.put("cemento_kg", round(superficie * 33.0));
        res.put("arena_m3", round(superficie * 0.072));
        res.put("piedra_m3", round(superficie * 0.072));
        res.put("hierro_m8_m", round(superficie * 7.0));
        res.put("hierro_m6_m", round(superficie * 4.0));
        return res;
    }

    //Calcula paño de pisos: superficie + 10% extra por recortes. Devuelve superficie en m2.

    public Map<String, Object> calcularPisos(double ancho, double largo) {
        Map<String, Object> res = new HashMap<>();
        double superficie = calcularSuperficie(largo, ancho);
        double conRecortes = superficie * 1.10; // +10%
        res.put("superficie_m2", round(superficie));
        res.put("superficie_con_recortes_m2", round(conRecortes));
        return res;
    }

    //Calcula litros de pintura. Rinde 6 m2 por litro.

    public Map<String, Object> calcularPintura(double superficie) {
        Map<String, Object> res = new HashMap<>();
        res.put("superficie_m2", round(superficie));
        double litros = superficie / 6.0;
        res.put("litros", round(litros));
        return res;
    }

    /**
     * Calcula iluminación mínima: superficie * 0.20
     */
    public Map<String, Object> calcularIluminacion(double superficie) {
        Map<String, Object> res = new HashMap<>();
        res.put("superficie_m2", round(superficie));
        res.put("superficie_iluminacion_m2", round(superficie * 0.20));
        return res;
    }

    //----Ayudas, siseñol-----
    private double round(double v) {
        //redondea a 3 decimales para presentar resultados legibles
        return Math.round(v * 1000.0) / 1000.0;
    }
}

