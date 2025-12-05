package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173") 
public class UserController {
	
	@Autowired
	private UserDao userDao;

	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> login(@RequestBody User user) {
		User foundUser = userDao.findByUsername(user.getUsername());
		if (foundUser != null && foundUser.getPassword().equals(user.getPassword())) {
			Map<String, Object> response = new HashMap<>();
            response.put("username", foundUser.getUsername());
            response.put("password", foundUser.getPassword());
			return ResponseEntity.ok(response);
		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
	}
	
	@PostMapping("/change")
    public ResponseEntity<Map<String, Object>> change(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String newPassword = request.get("password");
        
        User user = userDao.findByUsername(username);
        if (user != null) {
            user.setPassword(newPassword);
            userDao.save(user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("username", username);
            response.put("password", newPassword);
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
	
	@GetMapping("/health")
	public ResponseEntity<String> healthCheck() {
		userDao.count(); // Just to ensure the repository is working
		return ResponseEntity.ok("Database Connection OK");
	}
	

}
