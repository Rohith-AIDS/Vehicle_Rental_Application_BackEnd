package com.example.My_Users.Service;
import com.example.My_Users.dto.AdminLoginRequest;
import com.example.My_Users.dto.AdminRegisterRequest;
import com.example.My_Users.entity.Admin;
import com.example.My_Users.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AdminService {
   @Autowired
   private AdminRepository adminRepository;
   @Autowired
   private PasswordEncoder passwordEncoder;  // 🔑 inject encoder
   public String registerAdmin(AdminRegisterRequest request) {
       if (adminRepository.findByAdminemail(request.getAdminemail()).isPresent()) {
           return "Admin with this email already exists!";
       }
       // hash password before saving
       String hashedPassword = passwordEncoder.encode(request.getAdminpassword());
       Admin admin = new Admin(request.getAdminemail(), hashedPassword);
       adminRepository.save(admin);
       return "Admin registered successfully!";
   }
   public String loginAdmin(AdminLoginRequest request) {
       return adminRepository.findByAdminemail(request.getAdminemail())
               .map(admin -> {
                   // match raw password with hashed
                   if (passwordEncoder.matches(request.getAdminpassword(), admin.getAdminpassword())) {
                       return "Admin logged in successful!";
                   } else {
                       return "Invalid password!";
                   }
               })
               .orElse("Admin not found!");
   }
}