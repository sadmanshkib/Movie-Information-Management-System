package com.movieapp.vo;

public class User {
    private String username;
    private String userpass;
    private String role;  // new

    // existing getters/setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getUserpass() { return userpass; }
    public void setUserpass(String userpass) { this.userpass = userpass; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}