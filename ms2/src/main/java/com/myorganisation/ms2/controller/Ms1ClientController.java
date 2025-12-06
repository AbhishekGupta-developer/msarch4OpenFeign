package com.myorganisation.ms2.controller;

import com.myorganisation.ms2.service.Ms1ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ms-1")
public class Ms1ClientController {

    @Autowired
    private Ms1ClientService ms1ClientService;

    @GetMapping
    ResponseEntity<String> ms2ServerStatus() {
        return ms1ClientService.ms1ServerStatus();
    }

    @GetMapping("/api")
    ResponseEntity<String> ms2ServerApiStatus() {
        return ms1ClientService.ms1ServerApiStatus();
    }
}
