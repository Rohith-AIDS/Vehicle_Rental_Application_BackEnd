package com.example.My_Users.Controller;
import com.example.My_Users.dto.AdminLoginRequest;
import com.example.My_Users.dto.AdminRegisterRequest;
import com.example.My_Users.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {
   @Autowired
   private AdminService adminService;
   // Register
   @PostMapping("/register")
   public String registerAdmin(@RequestBody AdminRegisterRequest request) {
       return adminService.registerAdmin(request);
   }
   // Login
   @PostMapping("/login")
   public String loginAdmin(@RequestBody AdminLoginRequest request) {
       return adminService.loginAdmin(request);
   }
}