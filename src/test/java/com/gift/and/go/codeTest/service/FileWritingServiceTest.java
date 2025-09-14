package com.gift.and.go.codeTest.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gift.and.go.codeTest.exceptions.EmptyFileException;
import com.gift.and.go.codeTest.exceptions.EmptyOutputException;
import com.gift.and.go.codeTest.model.OutputLine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FileWritingServiceTest {
    private FileWritingService fileWritingService;

    private static final OutputLine OUTPUT_LINE = OutputLine.builder()
            .name("name")
            .transport("transport")
            .topSpeed(1.23d)
            .build();

    @BeforeEach
    void setup() {

        this.fileWritingService = new FileWritingService(new ObjectMapper());

    }

    @Test
    void should_return_json_string_in_byte() throws JsonProcessingException, EmptyOutputException {
        String jsonContent = new String(fileWritingService.export(Collections.nCopies(2, OUTPUT_LINE)), StandardCharsets.UTF_8);
        String expectedOutput = "[{\"name\":\"name\",\"transport\":\"transport\",\"topSpeed\":1.23},{\"name\":\"name\",\"transport\":\"transport\",\"topSpeed\":1.23}]";

        assertEquals(expectedOutput, jsonContent);
    }

    @ParameterizedTest
    @MethodSource("emptyListProvider")
    void throw_exception_when_list_has_nothing(List<OutputLine> outputLines){
        assertThrows(EmptyOutputException.class, () -> fileWritingService.export(outputLines));
    }

    @Test
    void throw_exception_when_parameter_is_null(){
        assertThrows(EmptyOutputException.class, () -> fileWritingService.export(null));
    }


    private static Stream<Arguments> emptyListProvider() {
        return Stream.of(
                Arguments.of(Collections.emptyList()),
                Arguments.of(List.of())
        );
    }

}
