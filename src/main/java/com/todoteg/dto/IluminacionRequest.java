package com.todoteg.dto;

public class IluminacionRequest {
	private Double superficie;
	
	

	public IluminacionRequest() {
		super();
	}

	public IluminacionRequest(Double superficie) {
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
