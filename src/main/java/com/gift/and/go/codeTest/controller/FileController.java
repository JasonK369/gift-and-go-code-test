package com.gift.and.go.codeTest.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/file")
@Slf4j
public class FileController {
    @PostMapping("process")
    public ResponseEntity<Void> process() {
        return ResponseEntity.ok().build();
    }

}
