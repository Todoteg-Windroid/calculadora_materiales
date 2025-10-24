package com.todoteg.dto;

public class PisoRequest {
	private Double ancho;
    private Double largo;
    
    
	public PisoRequest() {
		super();
	}
	public PisoRequest(Double ancho, Double largo) {
		super();
		this.ancho = ancho;
		this.largo = largo;
	}
	public Double getAncho() {
		return ancho;
	}
	public void setAncho(Double ancho) {
		this.ancho = ancho;
	}
	public Double getLargo() {
		return largo;
	}
	public void setLargo(Double largo) {
		this.largo = largo;
	}
    
    
}
