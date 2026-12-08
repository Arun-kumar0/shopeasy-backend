package com.example.shopeasy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.shopeasy.entity.Product;
import com.example.shopeasy.exception.ProductNotFoundException;
import com.example.shopeasy.repository.ProductRepository;

@Service
public class ProductService {
	
	
	private final ProductRepository productRepository;
	
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
//	Get all Products
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	// Add Products
	public Product addProduct(Product product) {
		return productRepository.save(product);
	}
	
	// Get product by Id
	public Product getProductById(Long id) {
		return productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product not found:" + id));
	}
	
	//Update Products
	public Product updateProduct(Long id, Product updatedProduct) {
		Product existingProduct = getProductById(id);
		
		existingProduct.setName(updatedProduct.getName());
		existingProduct.setDescription(updatedProduct.getDescription());
		existingProduct.setPrice(updatedProduct.getPrice());
		existingProduct.setStock(updatedProduct.getStock());
		existingProduct.setImageUrl(updatedProduct.getImageUrl());
		existingProduct.setCategory(updatedProduct.getCategory());
		
		return productRepository.save(existingProduct);
	}
	
	//Delete Products
	public void deleteProduct(Long id) {
		Product product = getProductById(id);
		productRepository.delete(product);
	}
}
