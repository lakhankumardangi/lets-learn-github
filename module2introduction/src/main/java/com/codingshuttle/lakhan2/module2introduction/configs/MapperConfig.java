package com.codingshuttle.lakhan2.module2introduction.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
  @Bean
  public ModelMapper getModelMapper() {
    return new ModelMapper();
  }
}
