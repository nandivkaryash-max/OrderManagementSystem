package com.velocity.oms.domain;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="full_name",nullable=false) private String fullName;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String password;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
 private boolean enabled=true;
 @Column(name="created_at",insertable=false,updatable=false) private Instant createdAt;
 protected User(){}
 public User(String fullName,String email,String password,Role role){this.fullName=fullName;this.email=email;this.password=password;this.role=role;}
 public Long getId(){return id;} public String getFullName(){return fullName;} public String getEmail(){return email;}
 public String getPassword(){return password;} public Role getRole(){return role;} public boolean isEnabled(){return enabled;}
}
