//package com.example.studentProfile.client;
//
//import java.util.List;
//
//import org.springframework.cloud.openfeign.FallbackFactory;
//import org.springframework.stereotype.Component;
//
//@Component
//public class SmsFallbackFactory implements FallbackFactory<SmsClient> {
//    @Override
//    public SmsClient create(Throwable cause) {
//        return studentId -> {
//            System.out.println("SMS service failed: " + cause.getMessage());
//            Sms fallback = new Sms();
//            fallback.setMarks(0);
//            fallback.setMessage("SMS Service Unavailable");
//            return List.of(fallback);
//        };
//    }
//}
//
