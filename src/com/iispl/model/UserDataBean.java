package com.iispl.model;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class UserDataBean {
	
	private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String password;
    private Role role;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public enum Role {
        ROLE_USER,
        ROLE_ADMIN,
        ROLE_SUPER_ADMIN
    }

    public enum Status {
        ACTIVE,
        INACTIVE,
        BLOCKED
    }

    public UserDataBean() {
    }
    
    public UserDataBean(String name) {
     this.fullName = name;
    }

	public UserDataBean(Long id, String name, String email, String phone, String role, String status,
			Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.fullName = name;
        this.email = email;
        this.phone = phone;
        this.role = Role.valueOf(role.toUpperCase());
        this.status = Status.valueOf(status.toUpperCase());
        this.createdAt = createdAt.toLocalDateTime();
        this.updatedAt = updatedAt.toLocalDateTime();
    }


    public Long getId() {
        return id;
    }


    public String getFullName() {
		return fullName;
	}

	public void setFullName(String name) {
		this.fullName = name;
	}
    
    public void setId(Long id) {
        this.id = id;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role.name();
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", Full Name ='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", role=" + role +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", password=" + password +
                '}';
    }
	
	
}
