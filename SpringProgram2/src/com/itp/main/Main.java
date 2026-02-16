package com.itp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.beans.Student;
import com.itp.resource.SpringConfigFile;

public class Main {
	public static void main(String args[])
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
//		
//		Student std = (Student)context.getBean("stdId1");
//		std.display();
//		
		
		Student std1 = (Student)context.getBean("sangam");
		std1.display();
		
		Student std2 = (Student)context.getBean("sangam1");
		std2.display();
		
	}
}
