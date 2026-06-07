package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.Users;
import in.sp.main.service.UserService;
import in.sp.main.service.UserServiceImpl;

@RestController
public class AuthController {
	@Autowired
	private UserServiceImpl userService;
	

	
	

	@PostMapping("/register")
	public Users registerUser(@RequestBody Users user) {
		return userService.UserRegister(user);
		
	}
	
	@PostMapping("/login")
	public Users loginuser(String email ) {
		return userService.getUser(email);
		
	}
	
	
}
