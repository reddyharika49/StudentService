package com.example.studentProfile.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fee {
	private int id;
	private int studentId;
	private String fee_Type;
	private long amount;

}
