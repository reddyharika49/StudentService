package com.example.studentProfile.contoller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentProfile.Service.StudentProfileService;
import com.example.studentProfile.client.StudentDto;
import com.example.studentProfile.entity.StudentProfile;

@RestController
@RequestMapping("studentprofile/")
public class StudentProfileController {
	@Autowired
	private StudentProfileService serviceObj;
	
	@GetMapping("/getAll_Profiles")
	public List<StudentProfile> getAllProfiles()
	{
		return serviceObj.getAllProfiles();
	}
	
//	@GetMapping("/profileById/{student_id}")
//	public Optional<StudentProfile> getProfileById(@PathVariable("student_id") int id)
//	{
//		return serviceObj.getProfileById(id);
//		
//	}
	
	@PostMapping("/addProfiles")
	public StudentProfile addProfile(@RequestBody StudentProfile profile)
	{
		return serviceObj.addProfile(profile);
	}
	 @GetMapping("/{student_id}")
	    public StudentDto getStudentById(@PathVariable("student_id") Integer id) {
	        return serviceObj.getStudentById(id);
	    }

}
