package com.todoteg.dto;

public class MuroRequest {
    private Integer espesor; // 20 o 30 cm
    private Double largo;
    private Double alto;
    
	public Integer getEspesor() {
		return espesor;
	}
	public void setEspesor(Integer espesor) {
		this.espesor = espesor;
	}
	public Double getLargo() {
		return largo;
	}
	public void setLargo(Double largo) {
		this.largo = largo;
	}
	public Double getAlto() {
		return alto;
	}
	public void setAlto(Double alto) {
		this.alto = alto;
	}
    
    
}