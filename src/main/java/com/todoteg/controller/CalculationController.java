package com.todoteg.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
import com.todoteg.service.CalculationService;

@RestController
@RequestMapping("/api/calculations")
@CrossOrigin(origins = "*")
public class CalculationController {
    
    private final CalculationService calculationService;
    
    public CalculationController(CalculationService calculationService) {
		this.calculationService = calculationService;
	}

	@PostMapping("/muro")
    public ResponseEntity<CalculationResponse> calcularMuro(@RequestBody MuroRequest request) {
        return ResponseEntity.ok(calculationService.calcularMuro(request));
    }
    
    @PostMapping("/viga")
    public ResponseEntity<CalculationResponse> calcularViga(@RequestBody VigaRequest request) {
        return ResponseEntity.ok(calculationService.calcularViga(request));
    }
    
    @PostMapping("/columna")
    public ResponseEntity<CalculationResponse> calcularColumna(@RequestBody ColumnaRequest request) {
        return ResponseEntity.ok(calculationService.calcularColumna(request));
    }
    
    @PostMapping("/contrapiso")
    public ResponseEntity<CalculationResponse> calcularContrapiso(@RequestBody ContrapisoRequest request) {
        return ResponseEntity.ok(calculationService.calcularContrapiso(request));
    }
    
    @PostMapping("/techo")
    public ResponseEntity<CalculationResponse> calcularTecho(@RequestBody TechoRequest request) {
        return ResponseEntity.ok(calculationService.calcularTecho(request));
    }
    
    @PostMapping("/piso")
    public ResponseEntity<CalculationResponse> calcularPiso(@RequestBody PisoRequest request) {
        return ResponseEntity.ok(calculationService.calcularPiso(request));
    }
    
    @PostMapping("/pintura")
    public ResponseEntity<CalculationResponse> calcularPintura(@RequestBody PinturaRequest request) {
        return ResponseEntity.ok(calculationService.calcularPintura(request));
    }
    
    @PostMapping("/iluminacion")
    public ResponseEntity<CalculationResponse> calcularIluminacion(@RequestBody IluminacionRequest request) {
        return ResponseEntity.ok(calculationService.calcularIluminacion(request));
    }
    
    @GetMapping("/history")
    public ResponseEntity<List<Calculation>> getHistory() {
        return ResponseEntity.ok(calculationService.getHistory());
    }
}