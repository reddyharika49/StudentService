package com.example.studentProfile.client;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Component
public class FeeServiceCaller {
	   @Autowired
	    private FeeClient feeClient;

	    @CircuitBreaker(name = "feeServiceCB", fallbackMethod = "feeCircuitFallback")
	    @Retry(name = "feeServiceRetry")
	    
	    public List<Fee> getFees(Integer studentId) {
	        return feeClient.getFeesByStudentId(studentId);
	    }

	    public List<Fee> feeCircuitFallback(Integer studentId, Throwable t) {
	        Fee fallback = new Fee();
	        fallback.setAmount(0);
	        fallback.setFee_Type("Fee Service Unavailable");
	        return List.of(fallback);
	    }

}
