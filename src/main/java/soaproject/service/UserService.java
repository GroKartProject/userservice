package soaproject.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import soaproject.model.User;
import soaproject.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public Object getUserById(Long id) {
		return userRepository.findById(id).<Object>map(u -> u).orElseGet(() -> notFound(id));
	}

	private Map<String, Object> notFound(Long id) {
		Map<String, Object> response = new HashMap<>();
		response.put("status", "error");
		response.put("message", "User " + id + " not found");
		return response;
	}
}
