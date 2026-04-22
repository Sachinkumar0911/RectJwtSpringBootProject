package com.auth.service.Sevice;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth.service.dto.UserDto;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final UserService userService;
private final PasswordEncoder passwordEncoder;

    @Override
    public UserDto RegisterUser(UserDto userDto){
        //logic 
        //validation
        //verify password
     userDto.setPassword(passwordEncoder.encode(userDto.getPassword())); // for Encryt passworrd
        
        UserDto userDto1=userService.createUser(userDto);
        return userDto1;
    }


}
