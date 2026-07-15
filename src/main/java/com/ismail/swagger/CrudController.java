package com.ismail.swagger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CrudController {
	
	@GetMapping("/getUser")
	public User getUser() {
		return new User(100,"Ismail","ismail@123");
		
	}

}
record User(int id, String name, String pwd) {
	
}
