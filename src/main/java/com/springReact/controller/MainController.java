package com.springReact.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springReact.model.ProductEntity;
import com.springReact.model.ProductOrderStatusEntity;
import com.springReact.model.UserEntity;
import com.springReact.repo.ProductOrderStatusRepository;
import com.springReact.repo.ProductRepository;
import com.springReact.repo.UserRepository;

@RestController
public class MainController {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ProductOrderStatusRepository productOrderStatusRepository;
	
	@GetMapping("/profile/login")
	public List<UserEntity> userLogin(@RequestParam String email, @RequestParam String password) {
		String name = null;
		List<UserEntity> userList = new ArrayList<>();
		List<UserEntity> dbData = userRepository.findAll();
		boolean found = false;
		for (UserEntity dbUser : dbData) {
		    if (dbUser.getEmail().equals(email) &&
		        dbUser.getPassword().equals(password)) {
		        found = true;
			name = dbUser.getFirstname();
			userList.add(dbUser);
		        break;
		    }
		}
		if(found) {
			String message = name;
			return userList;
		}
		return userList;
	}
	
	@PostMapping("/users/addUsers")
	public void createUser(@RequestBody UserEntity User) {
		String name = User.getFirstname();
		userRepository.save(User);
	}
	
	@PostMapping("/products/addProduct")
	public void createProduct(@RequestBody ProductEntity Product) {
		String name = Product.getProductname();
		productRepository.save(Product);
	}
	
	@GetMapping("/products/getProducts")
	public List<ProductEntity> getProducts() {
		List<ProductEntity> productList = new ArrayList<>();
		List<ProductEntity> dbData = productRepository.findAll();
		boolean found = false;
		for (ProductEntity dbProduct : dbData) {
			productList.add(dbProduct);
		}
		return productList;
	}
	
	@PostMapping("/products/addToCart")
	public void addProductsToCart(@RequestBody ProductOrderStatusEntity product) {
		productOrderStatusRepository.save(product);
	}
}
