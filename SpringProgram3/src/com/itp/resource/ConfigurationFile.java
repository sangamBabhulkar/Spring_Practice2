package com.itp.resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.itp.employee.Employee;

@Configuration
public class ConfigurationFile {

	@Bean("empBeanId")
	public Employee Emp1()
	{
		Employee e1= new Employee();
		e1.setName("sangam");
		e1.setAge(22);
		e1.setLocation("pune");
		
		return e1;
	}
	
	@Bean("empBeanId2")
	public Employee Emp2()
	{
		Employee e1= new Employee();
		e1.setName("bobby");
		e1.setAge(22);
		e1.setLocation("pune");
		
		return e1;
	}
}
