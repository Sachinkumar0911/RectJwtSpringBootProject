package com.auth.service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.AuthorizeRequestsDsl;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig { // used for basic  security(Not JWT)
    
@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
    http.csrf(AbstractHttpConfigurer::disable); // no nedd csrf because we use front end an backend (only backend api use no fron end)

http.authorizeHttpRequests(authorizeHttpRequests->authorizeHttpRequests
    .requestMatchers("/api/v1/auth/Register").permitAll()
    .requestMatchers("/api/v1/auth/login").permitAll()
.anyRequest().authenticated()
).httpBasic(Customizer.withDefaults());

    return http.build();
}

  @Bean  
public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
}

//   @Bean  
// public UserDetailsService users(){
// User.UserBuilder userBuider=User.withDefaultPasswordEncoder();
// UserDetails user1=userBuider.username("sachin").password("12345").roles("admin").build();
// UserDetails user2=userBuider.username("Aviansh").password("xyz").roles("admin").build();
// UserDetails user3=userBuider.username("Ashutosh").password("abc").roles("admin").build();

// return new InMemoryUserDetailsManager(user1,user2,user3);
// }

}
