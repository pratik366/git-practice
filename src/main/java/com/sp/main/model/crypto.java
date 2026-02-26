package com.sp.main.model;

public class crypto {
	public crypto(String name, double priceUSD) {
		super();
		this.name = name;
		this.priceUSD = priceUSD;
	}
	private String name;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPriceUSD() {
		return priceUSD;
	}
	public void setPriceUSD(double priceUSD) {
		this.priceUSD = priceUSD;
	}
	private double priceUSD;
}
