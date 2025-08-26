package com.example.My_Users.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "admin")
public class Admin {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @Column(unique = true, nullable = false)
   private String adminemail;
   @Column(nullable = false)
   private String adminpassword;
   // Constructors
   public Admin() {}
   public Admin(String adminemail, String adminpassword) {
       this.adminemail = adminemail;
       this.adminpassword = adminpassword;
   }
   // Getters & Setters
   public Long getId() {
       return id;
   }
   public String getAdminemail() {
       return adminemail;
   }
   public void setAdminemail(String adminemail) {
       this.adminemail = adminemail;
   }
   public String getAdminpassword() {
       return adminpassword;
   }
   public void setAdminpassword(String adminpassword) {
       this.adminpassword = adminpassword;
   }
}