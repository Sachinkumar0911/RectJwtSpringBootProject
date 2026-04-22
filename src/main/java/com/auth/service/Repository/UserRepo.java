package com.auth.service.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.auth.service.entities.User;

public interface UserRepo extends JpaRepository<User,UUID>{
Optional<User>findByEmail(String Email);//custom methods
//boolean existByEmail(String Email);
boolean existsByEmail(String email);
}
