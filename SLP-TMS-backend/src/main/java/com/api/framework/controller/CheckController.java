package com.api.framework.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class CheckController {

    Logger logger = LoggerFactory.getLogger(CheckController.class);

    @GetMapping("/actuator/health")
    public ResponseEntity<Object> list() {
        logger.info("/actuator/health");
        return new ResponseEntity<>("", new HttpHeaders(), HttpStatus.OK);
    }
}
