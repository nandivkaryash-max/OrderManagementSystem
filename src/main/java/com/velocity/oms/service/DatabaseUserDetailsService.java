package com.velocity.oms.service;
import com.velocity.oms.repository.UserRepository; import org.springframework.security.core.userdetails.*; import org.springframework.stereotype.Service;
@Service
public class DatabaseUserDetailsService implements UserDetailsService {
 private final UserRepository users; public DatabaseUserDetailsService(UserRepository u){users=u;}
 @Override public UserDetails loadUserByUsername(String email){var u=users.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found"));return User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole().name()).disabled(!u.isEnabled()).build();}
}
