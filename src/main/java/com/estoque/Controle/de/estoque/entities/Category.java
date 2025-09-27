package com.estoque.Controle.de.estoque.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "category_tb")
public class Category implements Serializable {
	
	private static final long serialVersionUID = 1L;

//-----------------------ATTRIBUTES-----------------------//
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long categoryId;
	private String categoryName;
	
//-----------------------DEPENDENCIES-----------------------//
	
	@OneToMany(mappedBy = "productCategory") //nome da variável na classe "pai", classe que tem a um objeto da classe categoria
	private List<Product> categoryProducts = new ArrayList<>();
	
//-----------------------CONSTRUCTORS-----------------------//
	
	public Category() {}

	public Category(Long categoryId, String categoryName) {
		this.categoryId = categoryId;
		this.categoryName = categoryName;
	}
	
//-----------------------GETTERS AND SETTERS-----------------------//
	
	public Long getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

//-----------------------HASH CODE AND EQUALS-----------------------//
	
	@Override
	public int hashCode() {
		return Objects.hash(categoryId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Category other = (Category) obj;
		return Objects.equals(categoryId, other.categoryId);
	}
	
//-----------------------TO STRING METHOD-----------------------//
	
	@Override
	public String toString() {
		return "Category [categoryId=" + categoryId + ", categoryName=" + categoryName + "]";
	}
	
}
