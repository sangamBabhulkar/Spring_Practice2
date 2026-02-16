package com.ipt.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.beans.Student;
import com.itp.resource.ConfigurationFile;

public class Main {
	public static void main(String args[])
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(ConfigurationFile.class);
		
		Student std = (Student)context.getBean("student");
		std.display();
		
	}
}
