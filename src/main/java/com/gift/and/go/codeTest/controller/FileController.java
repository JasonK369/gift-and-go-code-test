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

    // create file reading service
    // *** implement reader service
    // - validate file content -> throw exception when there is any error
    // - transform it into list of dto

    // create file writing service
    // *** implement writer service
    // write the selected fields into file

    // controller
    // expose endpoint: takes input file, return output file

    // model classes
    // 1 output, 1 input

    // exceptions
    // format exception
    // data type exception



    // create processing


    @PostMapping("process")
    public ResponseEntity<Void> process(){
        return ResponseEntity.ok().build();
    }

}
