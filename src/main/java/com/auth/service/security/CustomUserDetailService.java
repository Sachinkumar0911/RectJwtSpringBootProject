package com.auth.service.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.auth.service.Repository.UserRepo;
import com.auth.service.entities.User;
import com.auth.service.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService  implements UserDetailsService{

    private final UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User user=  userRepo.findByEmail(username).orElseThrow(()-> new ResourceNotFoundException("Invalid Email or password!! "));
     
        // TODO Auto-generated method stub
        return user;
    }

}
