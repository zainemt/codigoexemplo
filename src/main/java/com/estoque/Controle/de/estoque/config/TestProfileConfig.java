package com.estoque.Controle.de.estoque.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.estoque.Controle.de.estoque.entities.Category;
import com.estoque.Controle.de.estoque.repositories.CategoryRepository;
import com.estoque.Controle.de.estoque.repositories.ProductRepository;

@Configuration
@Profile("test")
public class TestProfileConfig implements CommandLineRunner {

	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
		Category category1 = new Category(null, "Eletrônicos");
		Category category2 = new Category(null, "Vestuário");
		Category category3 = new Category(null, "Livros");
		Category category4 = new Category(null, "Papelaria");
		
		categoryRepository.saveAll(Arrays.asList(category1, category2, category3, category4));
		
	}

}
