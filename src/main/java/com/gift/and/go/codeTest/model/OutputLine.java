package com.gift.and.go.codeTest.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OutputLine {
    private String name;
    private String transport;
    private Double topSpeed;
}
