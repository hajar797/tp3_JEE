package com.hajar.products_app;

import com.hajar.products_app.entities.Product;
import com.hajar.products_app.repositories.ProductRepository;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductsAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductsAppApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository) {
		return args -> {
			productRepository.save(new Product(null, "PC", 5000, 10));
			productRepository.save(new Product(null, "Phone", 3000, 20));
			productRepository.save(new Product(null, "Tablet", 2000, 15));
		};
	}
}