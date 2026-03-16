package com.deloitte.Its.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(
    name = "users",
    uniqueConstraints = { @UniqueConstraint(name = "uk_user_email", columnNames = "email") }
)
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "user_id")
  
  private Long userId;

 
  @Size(max = 255)
  @Column(name = "name", nullable = false, length = 255)
  private String name;

 
  @Email
  @Size(max = 255)
  @Column(name = "email", nullable = false, length = 255)
  private String email;

 
  @Size(max = 255)
  @Column(name = "password", nullable = false, length = 255)
  private String password;

  @Size(max = 255)
  @Column(name = "profile", length = 255)
  private String profile;

 
  @Convert(converter = UserRoleConverter.class)
  @Column(name = "role", nullable = false)
  private UserRole role;

  public Long getUserId() { return userId; }
  public void setUserId(Long userId) { this.userId = userId; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }

  public String getProfile() { return profile; }
  public void setProfile(String profile) { this.profile = profile; }

  public UserRole getRole() { return role; }
  public void setRole(UserRole role) { this.role = role; }
}