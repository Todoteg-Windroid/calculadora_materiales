package com.todoteg.dto;

import java.util.Map;

public class CalculationResponse {
    private String type;
    private Double superficie;
    private Double volumen;
    private Map<String, Object> materials;
    
    
    
	public CalculationResponse() {
		super();
	}
	public CalculationResponse(String type, Double superficie, Double volumen, Map<String, Object> materials) {
		super();
		this.type = type;
		this.superficie = superficie;
		this.volumen = volumen;
		this.materials = materials;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Double getSuperficie() {
		return superficie;
	}
	public void setSuperficie(Double superficie) {
		this.superficie = superficie;
	}
	public Double getVolumen() {
		return volumen;
	}
	public void setVolumen(Double volumen) {
		this.volumen = volumen;
	}
	public Map<String, Object> getMaterials() {
		return materials;
	}
	public void setMaterials(Map<String, Object> materials) {
		this.materials = materials;
	}
    
    
}