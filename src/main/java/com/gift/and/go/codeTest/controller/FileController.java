package com.gift.and.go.codeTest.controller;

import com.gift.and.go.codeTest.model.InputLine;
import com.gift.and.go.codeTest.model.OutputLine;
import com.gift.and.go.codeTest.service.FileReaderService;
import com.gift.and.go.codeTest.service.FileWritingService;
import com.gift.and.go.codeTest.service.ObjectTransformService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/file")
@Slf4j
public class FileController {
    @Autowired
    private FileReaderService fileReaderService;

    @Autowired
    private FileWritingService fileWritingService;

    @Autowired
    private ObjectTransformService objectTransformService;

    @PostMapping(value = "process", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<byte[]> process(@RequestParam("file") MultipartFile file) throws Exception {
        List<InputLine> inputLines = fileReaderService.processFile(file);
        List<OutputLine> outputLines = inputLines.stream().map(objectTransformService::transformFrom).toList();

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"output.json\"");
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);

        return ResponseEntity.ok()
                .headers(headers)
                .body(fileWritingService.export(outputLines));
    }

}
