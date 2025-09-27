package com.estoque.Controle.de.estoque.resources;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estoque.Controle.de.estoque.entities.Product;
import com.estoque.Controle.de.estoque.entities.Dtos.ProductDTORequest;
import com.estoque.Controle.de.estoque.services.ProductService;

@RestController
@RequestMapping(value = "/product")
public class ProductResource {
	
	@Autowired
	private ProductService service;
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<Product> findById(@PathVariable UUID id) {
		Product product = service.findById(id);
		return ResponseEntity.ok().body(product);
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> findAll() {
		List<Product> productList = service.findAll();
		return ResponseEntity.ok().body(productList);
	}
	
	@PostMapping
	public ResponseEntity<Product> insert(@RequestBody ProductDTORequest RequestBodyProduct) {
		Product product = service.insert(RequestBodyProduct);
		return ResponseEntity.ok().body(product);
	}
	
	@DeleteMapping
	public ResponseEntity<Void> delete(@PathVariable UUID id) {
		service.delete(id);
		return ResponseEntity.ok().build();
	}

}
