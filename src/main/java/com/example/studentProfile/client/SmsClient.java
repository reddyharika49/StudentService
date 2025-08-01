package com.example.studentProfile.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "sms-service", url = "http://localhost:8082")
public interface SmsClient {
    @GetMapping("/sms/{studentId}")
    List<Sms> getSmsByStudentId(@PathVariable int studentId);
}



