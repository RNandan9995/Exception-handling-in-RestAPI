package com.nandan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {

	
	@GetMapping("/welcome")
	public String getWelcome() {
		String msg = "Hii..!! Welcome to my exception handling Page..";
		return msg;
	}
}
