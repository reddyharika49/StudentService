package com.example.studentProfile.client;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class StudentDto {
	  private int id;
	    private String name;
	    private String email;
	    private List<Fee> fees;
	    private List<Sms> sms;
		

}
