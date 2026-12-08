package com.example.shopeasy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shopeasy.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
	
}
