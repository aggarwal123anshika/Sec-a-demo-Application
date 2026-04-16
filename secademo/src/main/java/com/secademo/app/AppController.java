package com.secademo.app;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {
	@GetMapping("/login")
	public static String welcome() {
		return "Welcome to login page";
	}

}
