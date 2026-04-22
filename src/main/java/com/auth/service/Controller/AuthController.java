package com.auth.service.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.service.Sevice.AuthService;
import com.auth.service.dto.UserDto;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth/Register")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping
   public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(authService.RegisterUser(userDto));
   }
}
