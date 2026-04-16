package com.secademo.app.dto;

import org.springframework.http.HttpStatusCode;

public class UserLoginResDto {
	HttpStatusCode code;
	String name;
	String email;
	long id;
	String gender;
	public UserLoginResDto(HttpStatusCode code, String name, String email, long id, String gender) {
		this.code = code;
		this.name = name;
		this.email = email;
		this.id = id;
		this.gender = gender;
		
	}

}
