package com.springReact.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
	
	@GetMapping("/profile/login")
	public ResponseEntity<String> userLogin(@RequestParam String name, @RequestParam String password) {
		if((name.equalsIgnoreCase("hh") || name.equalsIgnoreCase("aa")) && (password.equalsIgnoreCase("nn") || password.equalsIgnoreCase("bb"))) {
			String message = "Hi " + name;
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
		return new ResponseEntity<>("Request failed", HttpStatus.BAD_REQUEST);
	}

}
