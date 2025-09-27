package com.estoque.Controle.de.estoque.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estoque.Controle.de.estoque.entities.Category;
import com.estoque.Controle.de.estoque.repositories.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public Category insert(Category category) {
        return categoryRepository.save(category);
    }

    public List<Category> findAll() {
		
		return categoryRepository.findAll();
	}
}
