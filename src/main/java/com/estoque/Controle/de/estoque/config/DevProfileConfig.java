package com.estoque.Controle.de.estoque.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class DevProfileConfig implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		
	}

}
