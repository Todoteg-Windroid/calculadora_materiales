package com.todoteg.dto;

public class VigaRequest {
    private Double largo;

	public VigaRequest() {
	}

	public VigaRequest(Double largo) {
		super();
		this.largo = largo;
	}

	public Double getLargo() {
		return largo;
	}

	public void setLargo(Double largo) {
		this.largo = largo;
	}
}
