package com.gift.and.go.codeTest.service;


import com.gift.and.go.codeTest.exceptions.EmptyFileException;
import com.gift.and.go.codeTest.exceptions.FileFormatException;
import com.gift.and.go.codeTest.model.InputLine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.util.ReflectionTestUtils;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class FileReaderServiceTest {
    private FileReaderService fileReaderService;
    private static final String UUID = "18148426-89e1-11ee-b9d1-0242ac120002";
    private static final String ID = "1X1D14";
    private static final String NAME = "John Smith";
    private static final String LIKES = "Likes Apricots";
    private static final String TRANSPORT = "Rides A Bike";
    private static final Double AVG_SPEED = 6.2d;
    private static final Double TOP_SPEED = 12.1d;
    private static final String VALIDATION_FLAG_VARIABLE_NAME = "isFileValidationEnable";



    @BeforeEach
    void setUp() {
        fileReaderService = new FileReaderService();
    }


    @Test
    void testProcessFile_ValidSingleRecord() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);

        String fileContent = "18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1";

        MockMultipartFile mockFile = createMockMultipartFile(fileContent);

        List<InputLine> inputLines = fileReaderService.processFile(mockFile);

        assertEquals(1, inputLines.size());

        InputLine inputLine = inputLines.get(0);
        assertAllFieldsInInputLineExists(inputLine);
    }

    @Test
    void testProcessFile_ValidMultipleRecord() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);

        String fileContent = """
                18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1
                18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1
                """;

        MockMultipartFile mockFile = createMockMultipartFile(fileContent);

        List<InputLine> inputLines = fileReaderService.processFile(mockFile);

        assertEquals(2, inputLines.size());

        assertAllFieldsInInputLineExists(inputLines.get(0));
        assertAllFieldsInInputLineExists(inputLines.get(1));
    }

    @Test
    void throw_exception_when_empty_file(){
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
        MockMultipartFile mockFile = createMockMultipartFile("");

        assertThrows(EmptyFileException.class, () -> fileReaderService.processFile(mockFile));
    }

    @Test
    void throw_exception_when_too_few_column(){
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
        MockMultipartFile mockFile = createMockMultipartFile("18148426-89e1-11ee-b9d1-0242ac120002");

        assertThrows(FileFormatException.class, () -> fileReaderService.processFile(mockFile));
    }

    @Test
    void throw_exception_when_too_many_column(){
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
        MockMultipartFile mockFile = createMockMultipartFile("18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1|Extra_column");

        assertThrows(FileFormatException.class, () -> fileReaderService.processFile(mockFile));
    }

    @Test
    void no_exception_when_too_many_column_and_feature_flag_is_off() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, false);
        MockMultipartFile mockFile = createMockMultipartFile("18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1|Extra_column");

        List<InputLine> inputLines = fileReaderService.processFile(mockFile);

        assertEquals(1, inputLines.size());

        InputLine inputLine = inputLines.get(0);
        InputLine expectInputLine = InputLine.builder()
                .uuid(UUID)
                .id(ID)
                .name(NAME)
                .likes(LIKES)
                .transport(TRANSPORT)
                .avgSpeed(AVG_SPEED)
                .topSpeed(TOP_SPEED)
                .build();

        assertEquals(expectInputLine, inputLine);
    }

    @Test
    void no_exception_when_multiple_column_and_feature_flag_is_off() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, false);
        MockMultipartFile mockFile = createMockMultipartFile(
                "18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1|Extra_column\n"
        + "18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1");

        List<InputLine> inputLines = fileReaderService.processFile(mockFile);

        assertEquals(2, inputLines.size());
        assertAllFieldsInInputLineExists(inputLines.get(0));
        assertAllFieldsInInputLineExists(inputLines.get(1));

    }

    @Test
    void throw_exception_when_empty_file_and_feature_flat_is_off() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, false);
        MockMultipartFile mockFile = createMockMultipartFile("");

        List<InputLine> inputLines = fileReaderService.processFile(mockFile);
        assertTrue(inputLines.isEmpty());
    }

    private MockMultipartFile createMockMultipartFile(String fileContent) {
        return new MockMultipartFile(
                "validate_content.txt", "validate_content.txt",
                MediaType.TEXT_PLAIN_VALUE,
                fileContent.getBytes(StandardCharsets.UTF_8)
        );
    }

    private void assertAllFieldsInInputLineExists(InputLine inputLine){
        InputLine expectInputLine = InputLine.builder()
                .uuid(UUID)
                .id(ID)
                .name(NAME)
                .likes(LIKES)
                .transport(TRANSPORT)
                .avgSpeed(AVG_SPEED)
                .topSpeed(TOP_SPEED)
                .build();

        assertEquals(expectInputLine, inputLine);
    }

}
