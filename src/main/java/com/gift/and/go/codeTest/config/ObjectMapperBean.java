package com.gift.and.go.codeTest.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;

public class ObjectMapperBean {
    @Bean
    ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
