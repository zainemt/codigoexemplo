package com.estoque.Controle.de.estoque.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estoque.Controle.de.estoque.entities.Category;
import com.estoque.Controle.de.estoque.entities.Product;
import com.estoque.Controle.de.estoque.entities.Dtos.ProductDTORequest;
import com.estoque.Controle.de.estoque.repositories.ProductRepository;
import com.estoque.Controle.de.estoque.repositories.CategoryRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository repository;
	@Autowired
	private CategoryRepository categoryRepository;
	
	public Product findById(UUID id) {
		Optional<Product> product = repository.findById(id);
		return product.get();
	}
	
	public List<Product> findAll() {
		
		return repository.findAll();
	}
	
	public Product insert(ProductDTORequest product) {

		Optional<Category> category = categoryRepository.findById(product.getCategoryId());

		Product obj = new Product(
			null, 
			product.getProductName(), 
			product.getProductDescription(), 
			product.getProductPrice(), 
			1, 
			category.get()
		);

		return repository.save(obj);
	}
	
	public void delete(UUID id) {
		repository.deleteById(id);
	}
	
}
