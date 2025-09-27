package com.estoque.Controle.de.estoque.entities.Dtos;

import java.io.Serializable;

public class ProductDTORequest implements Serializable {

	private static final long serialVersionUID = 1L;
	
    private String productName;
	private String productDescription;
	private Double productPrice;
	private long categoryId;

	public ProductDTORequest() {}

	public ProductDTORequest(String productName, String productDescription, Double productPrice, long categoryId) {
		this.productName = productName;
		this.productDescription = productDescription;
		this.productPrice = productPrice;
		this.categoryId = categoryId;
	}

	public String getProductName() {
		return productName;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public long getCategoryId() {
		return categoryId;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public void setCategoryId(long categoryId) {
		this.categoryId = categoryId;
	}
}
