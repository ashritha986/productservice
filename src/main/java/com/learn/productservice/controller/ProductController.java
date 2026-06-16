package com.learn.productservice.controller;

import com.learn.productservice.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
	
	@GetMapping("/products/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable Integer id) {
		 
		Product product = new Product();
		
		product.setProductId(id);              
		product.setProductName("Laptop");      
		product.setCategory("Electronics");
		product.setPrice(1200);
		
		return ResponseEntity.ok(product);
	}
}