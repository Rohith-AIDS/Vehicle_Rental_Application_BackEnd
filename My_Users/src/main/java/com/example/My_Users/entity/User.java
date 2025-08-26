package com.example.My_Users.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "my_users")
public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @Column(unique = true, nullable = false)
   private String email;
   @Column(unique = true, nullable = false)
   private String license_no;
   @Column(nullable = false)
   private String mypassword;
   public User() {}
   public User(String email, String license_no, String mypassword) {
       this.email = email;
       this.license_no = license_no;
       this.mypassword = mypassword;
   }
  
   public Long getId() {
       return id;
   }
   public String getEmail() {
       return email;
   }
   public void setEmail(String email) {
       this.email = email;
   }
   public String getLicense_no() {
       return license_no;
   }
   public void setLicense_no(String license_no) {
       this.license_no = license_no;
   }
   public String getMypassword() {
       return mypassword;
   }
   public void setMypassword(String mypassword) {
       this.mypassword = mypassword;
   }
}
