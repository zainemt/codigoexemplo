package com.estoque.Controle.de.estoque.enums;

import java.util.List;

import com.estoque.Controle.de.estoque.entities.Product;

public enum ProductStatus {
	
	available(1),
	noStock(2),
	unavailable(3),
	promotion(4);
	
	private int code;

	ProductStatus(int code) {
		this.code = code;
	}
	
	public int getCode() {
		return code;
	}

	public static ProductStatus valueOf(int code) {
		for (ProductStatus value : ProductStatus.values()) {
			if (value.getCode() == code) {
				return value;
			}
		}
		return null;
	}
	
	public static List<Product> returnEnum(List<Product> list) {
		//atribuir list de dto de usuários convertendo o tipo númerico que define o status para o enumerado que pode ser printado
		return null;
	}

}
