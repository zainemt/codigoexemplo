package com.estoque.Controle.de.estoque.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estoque.Controle.de.estoque.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

}
