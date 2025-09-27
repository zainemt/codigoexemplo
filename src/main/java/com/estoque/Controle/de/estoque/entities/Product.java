package com.estoque.Controle.de.estoque.entities;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "products_tb")
public class Product implements Serializable {

	private static final long serialVersionUID = 1L;

//-----------------------ATTRIBUTES-----------------------//
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID productId;
	private String productName;
	private String productDescription;
	private Double productPrice;
	private int productStatus;

//----------------------------------------------//
	
	@ManyToOne
	@JoinColumn(name = "categoria_id") //nome da coluna na tabela de produto que terá o id da categoria associada
	private Category productCategory;
	
//-----------------------CONSTRUCTORS-----------------------//
	
	public Product() {}
	
	public Product(UUID productId, String productName, String productDescription, Double productPrice, int productStatus, Category productCategory) {
		this.productId = productId;
		this.productName = productName;
		this.productDescription = productDescription;
		this.productPrice = productPrice;
		this.productStatus = productStatus;
		this.productCategory = productCategory;
	}

//-----------------------GETTERS AND SETTERS-----------------------//
	
	public UUID getProductId() {
		return productId;
	}
	public void setProductId(UUID productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductDescription() {
		return productDescription;
	}
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public Double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public int getProductStatus() {
		return productStatus;
	}
	public void setProductStatus(int productStatus) {
		this.productStatus = productStatus;
	}
	
	public Category getProductCategory() {
		return productCategory;
	}
	public void setProductCategory(Category productCategory) {
		this.productCategory = productCategory;
	}
	
//-----------------------HASH CODE AND EQUALS-----------------------//

	@Override
	public int hashCode() {
		return Objects.hash(productId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(productId, other.productId);
	}

//-----------------------TO STRING METHOD-----------------------//
	
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", productDescription="
				+ productDescription + ", productPrice=" + productPrice + ", productStatus=" + productStatus + "]";
	}
	
}
