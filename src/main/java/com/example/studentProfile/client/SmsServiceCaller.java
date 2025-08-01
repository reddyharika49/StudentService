package com.example.studentProfile.client;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Component
public class SmsServiceCaller {
	@Autowired
    private SmsClient smsClient;

    @CircuitBreaker(name = "smsServiceCB", fallbackMethod = "smsCircuitFallback")
    @Retry(name = "smsServiceRetry")
    public List<Sms> getSms(Integer studentId) {
        return smsClient.getSmsByStudentId(studentId);
    }

    public List<Sms> smsCircuitFallback(Integer studentId, Throwable t) {
        Sms fallback = new Sms();
        fallback.setMarks(0);
        fallback.setMessage("SMS Service Unavailable");
        return List.of(fallback);
    }

}
