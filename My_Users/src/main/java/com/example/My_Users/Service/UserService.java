package com.example.My_Users.Service;
import com.example.My_Users.dto.RegisterRequest;
import com.example.My_Users.entity.User;
import com.example.My_Users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UserService {
	@Autowired
   private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
   
   
   public boolean login(String email, String password) {
       Optional<User> user = userRepository.findByEmailAndMypassword(email, password);
       return user.isPresent();  
   }
   

   
   public List<User> getAllUsers() {
       return userRepository.findAll();
   }
   
   public User getUserById(Long id) {
       Optional<User> user = userRepository.findById(id);
       return user.orElse(null); 
   }
   
   public String registeredUser(RegisterRequest request) {
	   Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
	   if (existingUser.isPresent()) {
		   return "Email already Exists";
	   }
	   User user = new User();
	   user.setEmail(request.getEmail());
	   user.setLicense_no(request.getLicense_no());
	   
	   String encodedPassword = passwordEncoder.encode(request.getMypassword());
	   user.setMypassword(encodedPassword);
	   
	   userRepository.save(user);
	   return "User registered";
   }
   
   public Optional<User> findByEmail(String email) {
	   return userRepository.findByEmail(email);
	}
}