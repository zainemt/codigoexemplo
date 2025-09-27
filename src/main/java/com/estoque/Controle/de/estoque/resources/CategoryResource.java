package com.estoque.Controle.de.estoque.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estoque.Controle.de.estoque.entities.Category;
import com.estoque.Controle.de.estoque.services.CategoryService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(value = "/categories")
public class CategoryResource {

	@Autowired
	private CategoryService service;
	
	@GetMapping
	public ResponseEntity<List<Category>> findAll() {
		List<Category> categories = service.findAll();
		return ResponseEntity.ok().body(categories);
	}

	@PostMapping
	public ResponseEntity<Category> insert(@RequestBody Category RequestBodyCategory) {
		Category category = service.insert(RequestBodyCategory);
		return ResponseEntity.ok().body(category);
	}
	
}
