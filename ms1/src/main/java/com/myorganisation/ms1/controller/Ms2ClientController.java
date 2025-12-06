package com.myorganisation.ms1.controller;

import com.myorganisation.ms1.service.Ms2ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ms-2")
public class Ms2ClientController {

    @Autowired
    private Ms2ClientService ms2ClientService;

    @GetMapping
    ResponseEntity<String> ms2ServerStatus() {
        return ms2ClientService.ms2ServerStatus();
    }

    @GetMapping("/api")
    ResponseEntity<String> ms2ServerApiStatus() {
        return ms2ClientService.ms2ServerApiStatus();
    }
}
