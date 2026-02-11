package com.goosage.lms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LmsHealthController {

    @GetMapping("/lms/health")
    public String health() {
        return "lms alive";
    }
}
