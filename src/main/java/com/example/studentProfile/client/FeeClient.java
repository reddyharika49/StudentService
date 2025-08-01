package com.example.studentProfile.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;




@FeignClient(name = "fee-service", url = "http://localhost:8081")
public interface FeeClient {
    @GetMapping("/fees/student/{studentId}")
    List<Fee> getFeesByStudentId(@PathVariable int studentId);
}

