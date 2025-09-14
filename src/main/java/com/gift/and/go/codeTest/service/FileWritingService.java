package com.gift.and.go.codeTest.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gift.and.go.codeTest.exceptions.EmptyOutputException;
import com.gift.and.go.codeTest.model.OutputLine;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

@Service
public class FileWritingService {
    private ObjectMapper objectMapper;
    public FileWritingService(ObjectMapper objectMapper){
        this.objectMapper = objectMapper;
    }

    public byte[] export(List<OutputLine> outputLines) throws JsonProcessingException, EmptyOutputException {
        if(Objects.isNull(outputLines) || outputLines.isEmpty()){
            throw new EmptyOutputException();
        }

        return objectMapper.writeValueAsString(outputLines).getBytes(StandardCharsets.UTF_8);
    }
}
