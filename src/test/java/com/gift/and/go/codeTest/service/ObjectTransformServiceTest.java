package com.gift.and.go.codeTest.service;

import com.gift.and.go.codeTest.model.InputLine;
import com.gift.and.go.codeTest.model.OutputLine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ObjectTransformServiceTest {
    private ObjectTransformService objectTransformService;

    private static final String UUID = "18148426-89e1-11ee-b9d1-0242ac120002";
    private static final String ID = "1X1D14";
    private static final String NAME = "John Smith";
    private static final String LIKES = "Likes Apricots";
    private static final String TRANSPORT = "Rides A Bike";
    private static final Double AVG_SPEED = 6.2d;
    private static final Double TOP_SPEED = 12.1d;

    private static final InputLine INPUT_LINE = InputLine.builder()
            .uuid(UUID)
            .id(ID)
            .name(NAME)
            .likes(LIKES)
            .transport(TRANSPORT)
            .avgSpeed(AVG_SPEED)
            .topSpeed(TOP_SPEED)
            .build();

    @BeforeEach
    void setup(){
        this.objectTransformService = new ObjectTransformService();
    }

    @Test
    void inputLine_should_transform_outputLine(){
        OutputLine outputLine = objectTransformService.transformFrom(INPUT_LINE);

        assertEquals(NAME, outputLine.getName());
        assertEquals(TRANSPORT, outputLine.getTransport());
        assertEquals(TOP_SPEED, outputLine.getTopSpeed());
    }

}
