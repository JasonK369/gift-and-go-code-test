package com.gift.and.go.codeTest.service;

import com.gift.and.go.codeTest.model.InputLine;
import com.gift.and.go.codeTest.model.OutputLine;
import org.springframework.stereotype.Service;

@Service
public class ObjectTransformService {
    public OutputLine transformFrom(InputLine inputLine){
        return OutputLine.builder()
                .transport(inputLine.getTransport())
                .name(inputLine.getName())
                .topSpeed(inputLine.getTopSpeed())
                .build();
    }
}
