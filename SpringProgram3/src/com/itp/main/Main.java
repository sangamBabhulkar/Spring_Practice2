package com.itp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.employee.Employee;
import com.itp.resource.ConfigurationFile;

public class Main {
	public static void main()
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(ConfigurationFile.class);
		
		Employee em1 = (Employee)context.getBean("empBeanId");
		em1.display();
		
		Employee em2 = (Employee)context.getBean("empBeanId2");
		em2.display();
	}
}
