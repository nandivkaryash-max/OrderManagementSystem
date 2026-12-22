package com.velocity.oms.security;
import org.springframework.beans.factory.annotation.Value; import org.springframework.context.annotation.*; import org.springframework.security.authentication.*; import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.config.http.SessionCreationPolicy; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.security.web.SecurityFilterChain; import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter; import org.springframework.web.cors.*;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean AuthenticationManager authenticationManager(AuthenticationConfiguration c)throws Exception{return c.getAuthenticationManager();}
 @Bean SecurityFilterChain filterChain(HttpSecurity http,JwtAuthFilter jwt,@Value("${app.cors.allowed-origin}") String origin)throws Exception{
  http.csrf(c->c.disable()).cors(c->c.configurationSource(r->{CorsConfiguration x=new CorsConfiguration();x.setAllowedOrigins(java.util.List.of(origin));x.setAllowedMethods(java.util.List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));x.setAllowedHeaders(java.util.List.of("*"));x.setAllowCredentials(true);return x;}))
   .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .authorizeHttpRequests(a->a.requestMatchers("/api/auth/**","/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**","/actuator/health").permitAll()
    .requestMatchers("/api/dashboard/**").hasAnyRole("ADMIN","MANAGER")
    .requestMatchers(org.springframework.http.HttpMethod.POST,"/api/products/**").hasAnyRole("ADMIN","MANAGER")
    .requestMatchers(org.springframework.http.HttpMethod.PUT,"/api/products/**").hasAnyRole("ADMIN","MANAGER")
    .requestMatchers(org.springframework.http.HttpMethod.DELETE,"/api/products/**").hasRole("ADMIN")
    .requestMatchers(org.springframework.http.HttpMethod.GET,"/api/orders").hasAnyRole("ADMIN","MANAGER")
    .requestMatchers(org.springframework.http.HttpMethod.PATCH,"/api/orders/*/status").hasAnyRole("ADMIN","MANAGER")
    .anyRequest().authenticated()).addFilterBefore(jwt,UsernamePasswordAuthenticationFilter.class);
  return http.build();
 }
}
