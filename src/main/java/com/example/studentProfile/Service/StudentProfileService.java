package com.example.studentProfile.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentProfile.client.Fee;
import com.example.studentProfile.client.FeeClient;
import com.example.studentProfile.client.FeeServiceCaller;
import com.example.studentProfile.client.Sms;
import com.example.studentProfile.client.SmsClient;
import com.example.studentProfile.client.SmsServiceCaller;
import com.example.studentProfile.client.StudentDto;
import com.example.studentProfile.entity.StudentProfile;
import com.example.studentProfile.repository.StudentProfileRepo;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class StudentProfileService {

    @Autowired
    private StudentProfileRepo repoObj;

    @Autowired
    private FeeServiceCaller feeServiceCaller;

    @Autowired
    private SmsServiceCaller smsServiceCaller;

    // ---------- Main Profile Method ----------

public StudentDto getStudentById(Integer studentId) {
    StudentProfile student = repoObj.findById(studentId)
        .orElseThrow(() -> new RuntimeException("Student not found"));

    List<Fee> fees = feeServiceCaller.getFees(studentId);
    List<Sms> sms = smsServiceCaller.getSms(studentId);

    StudentDto dto = new StudentDto();
    dto.setId(student.getId());
    dto.setName(student.getName());
    dto.setEmail(student.getEmail());
    dto.setFees(fees);
    dto.setSms(sms);

    return dto;
}

    // ---------- Other CRUD Methods ----------
    public List<StudentProfile> getAllProfiles() {
        return repoObj.findAll();
    }

    public StudentProfile addProfile(StudentProfile profile) {
        return repoObj.save(profile);
    }
}
