package com.example.studentProfile.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sms {
	
	private int id;
	private int studentId;
	private int marks;
	private String message;

}
