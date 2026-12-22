package com.velocity.oms.service;
import com.velocity.oms.domain.*; import com.velocity.oms.dto.ApiDtos.*; import com.velocity.oms.repository.UserRepository; import com.velocity.oms.security.JwtService;
import org.springframework.security.authentication.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service
public class AuthService {
 private final UserRepository users;private final PasswordEncoder encoder;private final AuthenticationManager auth;private final JwtService jwt;
 public AuthService(UserRepository u,PasswordEncoder e,AuthenticationManager a,JwtService j){users=u;encoder=e;auth=a;jwt=j;}
 public AuthResponse login(LoginRequest r){auth.authenticate(new UsernamePasswordAuthenticationToken(r.email(),r.password()));User u=users.findByEmail(r.email()).orElseThrow();return response(u);}
 @Transactional public AuthResponse register(RegisterRequest r){if(users.existsByEmail(r.email()))throw new IllegalArgumentException("Email is already registered");User u=users.save(new User(r.fullName(),r.email(),encoder.encode(r.password()),Role.CUSTOMER));return response(u);}
 private AuthResponse response(User u){return new AuthResponse(jwt.generate(u.getEmail(),u.getRole().name()),u.getId(),u.getFullName(),u.getEmail(),u.getRole().name());}
}
