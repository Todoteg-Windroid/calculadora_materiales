package com.todoteg.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.todoteg.dto.CalculationResponse;
import com.todoteg.dto.ColumnaRequest;
import com.todoteg.dto.ContrapisoRequest;
import com.todoteg.dto.IluminacionRequest;
import com.todoteg.dto.MuroRequest;
import com.todoteg.dto.PinturaRequest;
import com.todoteg.dto.PisoRequest;
import com.todoteg.dto.TechoRequest;
import com.todoteg.dto.VigaRequest;
import com.todoteg.entity.Calculation;
import com.todoteg.repo.CalculationRepository;

@Service
public class CalculationService {
    
    private final CalculationRepository calculationRepository;
    private final ObjectMapper objectMapper;
    
    public CalculationService(CalculationRepository calculationRepository, ObjectMapper objectMapper) {
		this.calculationRepository = calculationRepository;
		this.objectMapper = objectMapper;
	}

    private Double calcularSuperficie(Double largo, Double alto) {
        return largo * alto;
    }
    
    private Double calcularVolumen(Double largo, Double ancho, Double alto) {
        return largo * ancho * alto;
    }
    
    public CalculationResponse calcularMuro(MuroRequest request) {
        Double superficie = calcularSuperficie(request.getLargo(), request.getAlto());
        
        Map<String, Object> materials = new HashMap<>();
        
        if (request.getEspesor() == 30) {
            materials.put("cemento_kg", superficie * 15.2);
            materials.put("arena_m3", superficie * 0.115);
            materials.put("ladrillos", (int) Math.ceil(superficie * 120));
        } else if (request.getEspesor() == 20) {
            materials.put("cemento_kg", superficie * 10.9);
            materials.put("arena_m3", superficie * 0.09);
            materials.put("ladrillos", (int) Math.ceil(superficie * 90));
        }
        
        CalculationResponse response = new CalculationResponse(
            "Muro de " + request.getEspesor() + "cm",
            superficie,
            null,
            materials
        );
        
        saveCalculation("MURO", request, response);
        return response;
    }
    
    public CalculationResponse calcularViga(VigaRequest request) {
        Double largo = request.getLargo();
        
        Map<String, Object> materials = new HashMap<>();
        materials.put("cemento_kg", largo * 9);
        materials.put("arena_m3", largo * 0.02);
        materials.put("piedra_m2", largo * 0.02);
        materials.put("hierro_8_m", largo * 4);
        materials.put("hierro_4_m", largo * 3);
        
        CalculationResponse response = new CalculationResponse(
            "Viga",
            null,
            null,
            materials
        );
        
        saveCalculation("VIGA", request, response);
        return response;
    }
    
    public CalculationResponse calcularColumna(ColumnaRequest request) {
        Double largo = request.getLargo();
        
        Map<String, Object> materials = new HashMap<>();
        materials.put("cemento_kg", largo * 7.5);
        materials.put("arena_m3", largo * 0.016);
        materials.put("piedra_m2", largo * 0.016);
        materials.put("hierro_10_m", largo * 6);
        materials.put("hierro_4_m", largo * 3);
        
        CalculationResponse response = new CalculationResponse(
            "Columna",
            null,
            null,
            materials
        );
        
        saveCalculation("COLUMNA", request, response);
        return response;
    }
    
    public CalculationResponse calcularContrapiso(ContrapisoRequest request) {
        Double volumen = calcularVolumen(request.getLargo(), request.getAncho(), request.getEspesor());
        
        Map<String, Object> materials = new HashMap<>();
        materials.put("cemento_kg", volumen * 105);
        materials.put("arena_m3", volumen * 0.45);
        materials.put("piedra_m3", volumen * 0.9);
        
        CalculationResponse response = new CalculationResponse(
            "Contrapiso",
            null,
            volumen,
            materials
        );
        
        saveCalculation("CONTRAPISO", request, response);
        return response;
    }
    
    public CalculationResponse calcularTecho(TechoRequest request) {
        Double superficie = calcularSuperficie(request.getLargo(), request.getAncho());
        
        Map<String, Object> materials = new HashMap<>();
        materials.put("cemento_kg", superficie * 33);
        materials.put("arena_m3", superficie * 0.072);
        materials.put("piedra_m3", superficie * 0.072);
        materials.put("hierro_8_m", superficie * 7);
        materials.put("hierro_6_m", superficie * 4);
        
        CalculationResponse response = new CalculationResponse(
            "Techo",
            superficie,
            null,
            materials
        );
        
        saveCalculation("TECHO", request, response);
        return response;
    }
    
    public CalculationResponse calcularPiso(PisoRequest request) {
        Double superficie = calcularSuperficie(request.getLargo(), request.getAncho());
        Double superficieConRecortes = superficie * 1.10; // 10% extra
        
        Map<String, Object> materials = new HashMap<>();
        materials.put("superficie_m2", superficieConRecortes);
        
        CalculationResponse response = new CalculationResponse(
            "Piso",
            superficieConRecortes,
            null,
            materials
        );
        
        saveCalculation("PISO", request, response);
        return response;
    }
    
    public CalculationResponse calcularPintura(PinturaRequest request) {
        Double litros = request.getSuperficie() / 6.0;
        
        Map<String, Object> materials = new HashMap<>();
        materials.put("pintura_litros", litros);
        
        CalculationResponse response = new CalculationResponse(
            "Pintura",
            request.getSuperficie(),
            null,
            materials
        );
        
        saveCalculation("PINTURA", request, response);
        return response;
    }
    
    public CalculationResponse calcularIluminacion(IluminacionRequest request) {
        Double superficieIluminacion = request.getSuperficie() * 0.20;
        
        Map<String, Object> materials = new HashMap<>();
        materials.put("superficie_iluminacion_m2", superficieIluminacion);
        
        CalculationResponse response = new CalculationResponse(
            "Iluminación Natural",
            superficieIluminacion,
            null,
            materials
        );
        
        saveCalculation("ILUMINACION", request, response);
        return response;
    }
    
    // Guardar cálculo en BD
    private void saveCalculation(String type, Object request, CalculationResponse response) {
        try {
            Calculation calculation = new Calculation();
            calculation.setCalculationType(type);
            calculation.setInputData(objectMapper.writeValueAsString(request));
            calculation.setResults(objectMapper.writeValueAsString(response));
            calculationRepository.save(calculation);
        } catch (JsonProcessingException e) {
            // Log error
        }
    }
    

    public List<Calculation> getHistory() {
        return calculationRepository.findAllByOrderByCreatedAtDesc();
    }
}