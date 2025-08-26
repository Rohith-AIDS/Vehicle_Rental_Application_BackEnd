package com.example.My_Users.Controller;
import com.example.My_Users.Service.UserService;
import com.example.My_Users.dto.LoginRequest;
import com.example.My_Users.dto.RegisterRequest;
import com.example.My_Users.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
   @Autowired
   private UserService userService;
   
   @Autowired
   private PasswordEncoder passwordEncoder;
   
   @PostMapping("/login")
   public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
       String email = loginRequest.getEmail();
       String password = loginRequest.getMypassword();
       Optional<User> user = userService.findByEmail(email);
       if (user.isEmpty()) {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
       } 
       if (!passwordEncoder.matches(password, user.get().getMypassword())) {
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
       } 
       
        return ResponseEntity.ok("Login successful");
       
   }
   
   @PostMapping("/register")
   public ResponseEntity<String> registeredUser(@RequestBody RegisterRequest user){
	   String result = userService.registeredUser(user);
	   
	   if (result.equals("Email already exists")) {
		   return ResponseEntity.badRequest().body(result);
	   }
	   return ResponseEntity.ok(result);
   }
 
   
   @GetMapping
   public List<User> getAllUsers() {
       return userService.getAllUsers();
   }
   
   @GetMapping("/{id}")
   public User getUserById(@PathVariable Long id) {
       return userService.getUserById(id);
   }
}