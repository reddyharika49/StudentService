package com.example.studentProfile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.studentProfile.entity.StudentProfile;

@Repository
public interface StudentProfileRepo  extends JpaRepository<StudentProfile, Integer>{

}
