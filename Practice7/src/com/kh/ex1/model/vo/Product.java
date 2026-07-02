package com.kh.ex1.model.vo;

public class Product {
	
	// 필드부
	private String productName;
	private int price;
	private String brand;
	
	// 메소드부
	public Product() {
		
	}
	
	public String getProductName() {
		return this.productName;
	}
	
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public int getPrice() {
		return this.price;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public String getBrand() {
		return this.brand;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public void information() {
		System.out.println(productName + " / " + price + " / " + brand);
	}
	
}
