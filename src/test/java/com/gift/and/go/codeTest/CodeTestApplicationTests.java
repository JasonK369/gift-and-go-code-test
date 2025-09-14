package com.gift.and.go.codeTest;

import com.gift.and.go.codeTest.service.FileReaderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class CodeTestApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FileReaderService fileReaderService;

    private static final String VALIDATION_FLAG_VARIABLE_NAME = "isFileValidationEnable";

    private static final String PATH = "/file/process";

    private static final String VALID_FILE_LINE = "18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1";
    private static final String INVALID_NUMBER_FILE_LINE = "18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6a.2|12b.1";
    private static final String TOO_MANY_COLUMN_FILE_LINE = "18148426-89e1-11ee-b9d1-0242ac120002|1X1D14|John Smith|Likes Apricots|Rides A Bike|6.2|12.1|EXTRA_COLUMN";
    private static final String TOO_FEW_COLUMN_FILE_LINE = "1|2|3";

    @Test
    void returnTransformedObject() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
        mockMvc.perform(multipart(PATH).file("file",
                new MockMultipartFile(
                        "validate_content.txt", "validate_content.txt",
                        MediaType.TEXT_PLAIN_VALUE,
                        VALID_FILE_LINE.getBytes(StandardCharsets.UTF_8)
                ).getBytes()
        )).andExpect(status().isOk());
    }

	@Test
	void throw_error_when_too_many_columns() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
		mockMvc.perform(multipart(PATH).file("file",
						new MockMultipartFile(
								"validate_content.txt", "validate_content.txt",
								MediaType.TEXT_PLAIN_VALUE,
								TOO_MANY_COLUMN_FILE_LINE.getBytes(StandardCharsets.UTF_8)
						).getBytes()
				)).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("File Processing Error"))
				.andExpect(jsonPath("$.message").value("Too many or not enough columns"));
	}

	@Test
	void throw_error_when_too_few_columns() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
		mockMvc.perform(multipart(PATH).file("file",
						new MockMultipartFile(
								"validate_content.txt", "validate_content.txt",
								MediaType.TEXT_PLAIN_VALUE,
								TOO_FEW_COLUMN_FILE_LINE.getBytes(StandardCharsets.UTF_8)
						).getBytes()
				)).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("File Processing Error"))
				.andExpect(jsonPath("$.message").value("Too many or not enough columns"));
	}

    @Test
    void throw_error_when_number_cannot_parse() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
        mockMvc.perform(multipart(PATH).file("file",
                        new MockMultipartFile(
                                "validate_content.txt", "validate_content.txt",
                                MediaType.TEXT_PLAIN_VALUE,
                                INVALID_NUMBER_FILE_LINE.getBytes(StandardCharsets.UTF_8)
                        ).getBytes()
                )).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Parsing error"));
    }

    @Test
    void throw_error_when_input_is_empty() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, true);
        mockMvc.perform(multipart(PATH).file("file",
                        new MockMultipartFile(
                                "validate_content.txt", "validate_content.txt",
                                MediaType.TEXT_PLAIN_VALUE,
                                "".getBytes(StandardCharsets.UTF_8)
                        ).getBytes()
                ))
//                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("File is empty"))
                .andExpect(jsonPath("$.message").value("File is empty, please check file content"));
    }

    @Test
    void throw_error_when_output_is_empty() throws Exception {
        ReflectionTestUtils.setField(fileReaderService, VALIDATION_FLAG_VARIABLE_NAME, false);
        mockMvc.perform(multipart(PATH).file("file",
                        new MockMultipartFile(
                                "validate_content.txt", "validate_content.txt",
                                MediaType.TEXT_PLAIN_VALUE,
                                "".getBytes(StandardCharsets.UTF_8)
                        ).getBytes()
                )).andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("Output is empty"))
                .andExpect(jsonPath("$.message").value("There is no output"));
    }


}
