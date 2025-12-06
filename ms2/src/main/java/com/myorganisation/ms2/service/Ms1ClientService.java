package com.myorganisation.ms2.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ms-1", url = "http://localhost:8081")
public interface Ms1ClientService {

    @GetMapping
    ResponseEntity<String> ms1ServerStatus();

    @GetMapping("/api")
    ResponseEntity<String> ms1ServerApiStatus();
}
