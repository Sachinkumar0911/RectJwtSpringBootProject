package com.auth.service.Sevice;

import java.time.Instant;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.auth.service.Repository.UserRepo;
import com.auth.service.dto.UserDto;
import com.auth.service.entities.Provider;
import com.auth.service.entities.User;
import com.auth.service.exception.ResourceNotFoundException;
import com.auth.service.helper.UserHelper;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final ModelMapper modelMapper;
    private final UserRepo userRepo;

 //  Constructor Injection
    public UserServiceImpl(ModelMapper modelMapper, UserRepo userRepo) {
        this.modelMapper = modelMapper;
        this.userRepo = userRepo;
    }

    @Override
    @Transactional
    public UserDto createUser(UserDto userdto) {
       if(userdto.getEmail().equals("") || userdto.getEmail().isBlank()){
       throw new IllegalArgumentException("Email is required");

        } 
        if(userRepo.existsByEmail(userdto.getEmail())){
            throw new IllegalArgumentException("Email id already exist");
        }
        // add more check and validatiuon

        User user=modelMapper.map(userdto, User.class);
       user.setProvider(userdto.getProvider()!=null?userdto.getProvider():Provider.LOCAL);// all user provicer details

       User savedUser=userRepo.save(user);//saved all users


        return modelMapper.map(savedUser, UserDto.class); // return data in user dto using model mapper
    }
@Override
public UserDto getUserByEmail(String email) {

    User user = userRepo.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

    return modelMapper.map(user, UserDto.class);
}

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {
    UUID uId = UserHelper.parseUUID(userId);
    User existingUser = userRepo.findById(uId)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "User id not found: " + userId));

    // Do NOT update email

    if (userDto.getName() != null)
        existingUser.setName(userDto.getName());

    if (userDto.getImage() != null)
        existingUser.setImage(userDto.getImage());

    if (userDto.getProvider() != null)
        existingUser.setProvider(userDto.getProvider());

    if (userDto.getPassword() != null)
        existingUser.setPassword(userDto.getPassword());

    // safer boolean handling (optional update logic)
    existingUser.setEnable(userDto.isEnable());
    existingUser.setUpdatedAt(Instant.now());

    User updatedUser = userRepo.save(existingUser);

    return modelMapper.map(updatedUser, UserDto.class);
}


    @Override
    public void deleteUser(String user_id) {
        UUID userId=UserHelper.parseUUID( user_id);
     User user= userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException(":user not found of given id"));
   userRepo.delete(user);
    }

    
    @Override
    public UserDto getUserById(String user_id) {
      User user= userRepo.findById(UserHelper.parseUUID(user_id)).orElseThrow(()->new ResourceNotFoundException(":user not found of given id"));
        return modelMapper.map(user, UserDto.class);
    }

    @Override
public Iterable<UserDto> getAllUsers() {
    return userRepo.findAll()
            .stream()
            .map(user -> modelMapper.map(user, UserDto.class))
            .toList();
}

}
