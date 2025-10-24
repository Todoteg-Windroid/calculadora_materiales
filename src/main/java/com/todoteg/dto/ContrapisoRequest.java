package com.todoteg.dto;

public class ContrapisoRequest {
	private Double espesor;
    private Double ancho;
    private Double largo;
    
	public ContrapisoRequest() {
	}
	public ContrapisoRequest(Double espesor, Double ancho, Double largo) {
		super();
		this.espesor = espesor;
		this.ancho = ancho;
		this.largo = largo;
	}
	public Double getEspesor() {
		return espesor;
	}
	public void setEspesor(Double espesor) {
		this.espesor = espesor;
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
