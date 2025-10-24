package com.todoteg.dto;

public class ColumnaRequest {
    private Double largo;

	public ColumnaRequest() {
	}

	public ColumnaRequest(Double largo) {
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
