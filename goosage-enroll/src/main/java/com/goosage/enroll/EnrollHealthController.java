package com.goosage.enroll;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnrollHealthController {

    @GetMapping("/enroll/health")
    public String health() {
        return "enroll alive";
    }
}
