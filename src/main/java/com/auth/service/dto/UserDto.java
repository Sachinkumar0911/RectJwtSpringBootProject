package com.auth.service.dto;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;


import com.auth.service.entities.Provider;
import com.auth.service.entities.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto { // just like entity but connect all the layers(service,controller)

   private UUID id;

 
    private String email;
    
 
    private String name;
    
    private String password;
    private String image;

    private boolean enable = true;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

     private Provider provider = Provider.LOCAL;

private Set<RoleDto> roles = new HashSet<>();
}
