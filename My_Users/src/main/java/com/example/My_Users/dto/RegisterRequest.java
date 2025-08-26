package com.example.My_Users.dto;

public class RegisterRequest {
	private String email;
	private String mypassword;
	private String license_no;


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
