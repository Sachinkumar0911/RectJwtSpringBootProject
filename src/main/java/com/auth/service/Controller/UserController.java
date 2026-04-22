package com.auth.service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.service.Sevice.UserService;
import com.auth.service.dto.UserDto;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    
    private final UserService userService; 
 //  Constructor Injection (fixes error)
    public UserController(UserService userService) {
        this.userService = userService;
    }
    //create user api
   @PostMapping
   public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){
//return ResponseEntity.ok(userService.createUser(userDto));
System.out.println("---------------------in controller");
return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userDto));   
}

// get user api

@GetMapping
public ResponseEntity<Iterable<UserDto>> getAllUser(){
    System.out.println("---------------------Get in controller");
    return ResponseEntity.ok(userService.getAllUsers());
}

// get user by email id
@GetMapping("/email/{email}")
public ResponseEntity<UserDto>getUserByEmail(@PathVariable ("email") String email){
System.out.println("---------------------Get opt");
   return ResponseEntity.ok(userService.getUserByEmail(email)); 
}

@DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable("userId") String userId){
        userService.deleteUser(userId);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updatedUser(@RequestBody UserDto userdto,@PathVariable("userId") String userId){
    return ResponseEntity.ok(userService.updateUser(userdto, userId));
    }

     @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("userId") String userId){
    return ResponseEntity.ok(userService.getUserById(userId));
    }


}
