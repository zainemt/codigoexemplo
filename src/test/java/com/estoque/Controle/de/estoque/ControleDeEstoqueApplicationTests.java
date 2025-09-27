package com.estoque.Controle.de.estoque;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ControleDeEstoqueApplicationTests {

	@Test
	public void SomaService_Soma_ReturnInt() {
		//Arrange
		int numero1 = 1;
		int numero2 = 2;
		int expected = 3;

		//Act
		int result = numero1 + numero2;

		//Assert
		assertEquals(expected, result);
	}

}
