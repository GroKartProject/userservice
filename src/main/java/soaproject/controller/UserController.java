package soaproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soaproject.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	// ADMIN only - see SecurityConfig
	@GetMapping
	public Object getAllUsers() {
		return userService.getAllUsers();
	}

	@GetMapping("/{id}")
	public Object getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}
}
