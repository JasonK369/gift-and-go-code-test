package com.gift.and.go.codeTest.service;

import com.gift.and.go.codeTest.exceptions.EmptyFileException;
import com.gift.and.go.codeTest.exceptions.FileFormatException;
import com.gift.and.go.codeTest.model.InputLine;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@Slf4j
public class FileReaderService {
    @Value(value = "${file.validation.enabled}")
    private boolean isFileValidationEnable;
    private static final String COLUMN_DELIMITER_REGEX = "\\|";

    public List<InputLine> processFile(MultipartFile file) throws Exception {
        try {
            // Read the txt file content
            String content = new String(file.getBytes(), StandardCharsets.UTF_8);
            if(isFileValidationEnable) {
                checkFileIsEmpty(content);
            }

            // Split by lines and process each line
            List<String> lines = Arrays.stream(content.split("\\r?\\n")).filter(line -> !line.trim().isEmpty()).toList();
            if(isFileValidationEnable) {
                validateFileContent(lines);
            }

            List<InputLine> inputLines = new ArrayList<>();

            // Process each line
            for (String s : lines) {
                String line = s.trim();
                if (!line.isEmpty()) {
                    log.debug("Processing line: {}", s);

                    List<String> fields = Arrays.stream(line.split(COLUMN_DELIMITER_REGEX)).toList();

                    inputLines.add(
                            InputLine.builder()
                                    .uuid(getActualValueOrReturnEmptyString(fields,0))
                                    .id(getActualValueOrReturnEmptyString(fields,1))
                                    .name(getActualValueOrReturnEmptyString(fields,2))
                                    .likes(getActualValueOrReturnEmptyString(fields,3))
                                    .transport(getActualValueOrReturnEmptyString(fields,4))
                                    .avgSpeed(Double.parseDouble(getActualValueOrReturnEmptyString(fields, 5)))
                                    .topSpeed(Double.parseDouble(getActualValueOrReturnEmptyString(fields, 6)))
                                    .build()
                    );
                }

            }

            // Return as ByteArrayResource with filename
            return inputLines;

        } catch (IOException e) {
            throw new IOException("Failed to process file: " + e.getMessage(), e);
        }
    }

    private void validateFileContent(List<String> lines) throws FileFormatException {
        for (String line : lines) {
            String[] lineFields = line.split(COLUMN_DELIMITER_REGEX);
            if (lineFields.length != 7) {
                throw new FileFormatException();
            }
        }
    }

    private void checkFileIsEmpty(String content) throws EmptyFileException {
        if(StringUtils.isBlank(content)){
            throw new EmptyFileException();
        }
    }

    private String getActualValueOrReturnEmptyString(List<String> fields, int index){
        try{
            return fields.get(index);
        }catch(IndexOutOfBoundsException indexOutOfBoundsException){
            log.warn("index [{}] in the list is not exist", index);
            return "";
        }
    }
}
