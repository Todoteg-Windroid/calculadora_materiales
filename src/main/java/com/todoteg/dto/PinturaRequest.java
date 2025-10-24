package com.todoteg.dto;

public class PinturaRequest {
	private Double superficie;

	
	
	public PinturaRequest() {
		super();
	}

	public PinturaRequest(Double superficie) {
		super();
		this.superficie = superficie;
	}

	public Double getSuperficie() {
		return superficie;
	}

	public void setSuperficie(Double superficie) {
		this.superficie = superficie;
	}
}
