package com.myorganisation.ms1.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ms-2", url = "http://localhost:8082")
public interface Ms2ClientService {

    @GetMapping
    ResponseEntity<String> ms2ServerStatus();

    @GetMapping("/api")
    ResponseEntity<String> ms2ServerApiStatus();
}
