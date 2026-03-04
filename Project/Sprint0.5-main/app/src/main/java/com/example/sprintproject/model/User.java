package com.example.sprintproject.model;

import com.example.sprintproject.enums.Role;
public class User {
    private String name;
    private String email;
    private String id;
    private String password;
    private Role role;

    public User() {
        //empty constructor here
    }

    public User(String n, String e, String p, Role r, String id) {
        name = n;
        email = e;
        password = p;
        role = r;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Role getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setId(String id) {
        this.id = id;
    }
}
