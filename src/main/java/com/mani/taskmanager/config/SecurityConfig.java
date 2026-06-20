package com.mani.taskmanager.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.mani.taskmanager.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //this class contains Spring configuration rules.
public class SecurityConfig {
    @Autowired
    private JwtFilter jwtFilter;
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/user/add", "/user/login").permitAll()
                        .requestMatchers("/assignment/add", "/task/add").hasRole("ADMIN")
                        .requestMatchers("/assignment/update-status/**").hasAnyRole("USER", "ADMIN")
                        .anyRequest().authenticated()).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
}
/*Request
   ↓
SecurityFilterChain
   ↓
Controller

HttpSecurity http
This object is used to define:

authentication rules
authorization rules
login settings

CSRF protection is mainly needed for html forms+ browser sessions
*/

/*Frontend
   ↓
PasswordEncoder
   ↓
hashed password
   ↓
Database*/