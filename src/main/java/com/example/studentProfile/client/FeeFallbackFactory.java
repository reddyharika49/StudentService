//package com.example.studentProfile.client;
//
//import java.util.List;
//
//import org.springframework.cloud.openfeign.FallbackFactory;
//import org.springframework.stereotype.Component;
//
//@Component
//public class FeeFallbackFactory implements FallbackFactory<FeeClient> {
//    @Override
//    public FeeClient create(Throwable cause) {
//        return studentId -> {
//            System.out.println("Fee service failed: " + cause.getMessage());
//            Fee fallback = new Fee();
//            fallback.setAmount(0);
//            fallback.setFee_Type("Fee Service Unavailable");
//            return List.of(fallback);
//        };
//    }
//}
//
