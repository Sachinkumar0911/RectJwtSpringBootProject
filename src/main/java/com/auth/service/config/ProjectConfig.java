package com.auth.service.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class ProjectConfig { // used for model mapper to convert dto to entity

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}