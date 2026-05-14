	package com.example.qadev.model;

	import jakarta.persistence.*;
	import java.time.LocalDateTime;

import com.example.qadev.enums.Role;

	@Entity
	@Table(name = "users")
	public class User {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String fullName;
	    

	    @Column(unique = true, nullable = false)
	    private String email;

	    @Column(unique = true, nullable = false)
	    private String phone;

	    @Column(nullable = false)
	    private String passwordHash;
	    
	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private Role role;

	    private LocalDateTime createdAt = LocalDateTime.now();

	    public Long getId() {
	        return id;
	    }

	    public String getFullName() {
	        return fullName;
	    }

	    public void setFullName(String fullName) {
	        this.fullName = fullName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getPhone() {
	        return phone;
	    }

	    public void setPhone(String phone) {
	        this.phone = phone;
	    }

	    public String getPasswordHash() {
	        return passwordHash;
	    }

	    public void setPasswordHash(String passwordHash) {
	        this.passwordHash = passwordHash;
	    }
	    
	    public Role getRole() {
	        return role;
	    }

	    public void setRole(Role role) {
	        this.role = role;
	    }
	    
	}

