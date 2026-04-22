package com.auth.service.Sevice;

import com.auth.service.dto.UserDto;

public interface UserService {

    //create user
    UserDto createUser(UserDto userdto);
   //het user by email
    UserDto getUserByEmail(String Email);
 //update user
    UserDto updateUser(UserDto userdto,String user_id );

    //delete user
    void deleteUser(String user_id);

    UserDto getUserById(String userDto);

    //get all users
    Iterable<UserDto> getAllUsers();


}
