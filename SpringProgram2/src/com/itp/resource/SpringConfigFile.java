package com.itp.resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.itp.beans.Student;

@Configuration
public class SpringConfigFile {
	
	@Bean("sangam")
	public Student createstdId1()
	{
		Student std = new Student();
		
		std.setName("sangam");
		std.setRollno(1);
		std.setEmail("sangam@gmail.com");
		
		return std;
	}
	
	@Bean("sangam1")
	public Student createstdId2()
	{
		Student std = new Student();
		
		std.setName("Bobby");
		std.setRollno(2);
		std.setEmail("Bobby.com");
		
		return std;
	}

}
