package com.auth.service.exception;

public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String  mesage){
        super(mesage);
    }
 public ResourceNotFoundException(){
super("Resource Not Found");

 }

}
