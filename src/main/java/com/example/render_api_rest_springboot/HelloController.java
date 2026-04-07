package com.example.render_api_rest_springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

	@GetMapping("/hola")
	public String holaMundo() {
		return "Hola Mundo desde Spring Boot";
	}
}