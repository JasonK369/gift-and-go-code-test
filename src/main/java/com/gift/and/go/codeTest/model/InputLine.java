package com.gift.and.go.codeTest.model;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InputLine {
    private String uuid;
    private String id;
    private String name;
    private String likes;
    private String transport;
    private Double avgSpeed;
    private Double topSpeed;
}
