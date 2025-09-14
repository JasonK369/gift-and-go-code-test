package com.gift.and.go.codeTest.service;

import com.gift.and.go.codeTest.exceptions.EmptyFileException;
import com.gift.and.go.codeTest.exceptions.FileFormatException;
import com.gift.and.go.codeTest.model.InputLine;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class FileReaderService {
    private static final String COLUMN_DELIMITER_REGEX = "\\|";

    public List<InputLine> processFile(MultipartFile file) throws Exception {
        try {
            // Read the txt file content
            String content = new String(file.getBytes(), StandardCharsets.UTF_8);
            checkFileIsEmpty(content);

            // Split by lines and process each line
            String[] lines = content.split("\\r?\\n");
            validateFileContent(lines);


            List<InputLine> inputLines = new ArrayList<>();

            // Process each line
            for (String s : lines) {
                String line = s.trim();
                if (!line.isEmpty()) {
                    log.debug("Processing line: {}", s);

                    String[] fields = line.split(COLUMN_DELIMITER_REGEX);
                    inputLines.add(
                            InputLine.builder()
                                    .uuid(fields[0])
                                    .id(fields[1])
                                    .name(fields[2])
                                    .likes(fields[3])
                                    .transport(fields[4])
                                    .avgSpeed(Double.parseDouble(fields[5]))
                                    .topSpeed(Double.parseDouble(fields[6]))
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

    private void validateFileContent(String[] lines) throws FileFormatException {
        for (String line : lines) {
            String[] lineFields = line.split(COLUMN_DELIMITER_REGEX);
            if (lineFields.length != 7) {
                throw new FileFormatException("Too many or not enough columns");
            }
        }
    }

    private void checkFileIsEmpty(String content) throws EmptyFileException {
        if(StringUtils.isBlank(content)){
            throw new EmptyFileException();
        }
    }

}
