package com.itp.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("sangam")
	private String name;
	@Value("99")
	private int marks;
	@Value("pune")
	private String city;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void display()
	{
		System.out.println("name is :"+name);
		System.out.println("marks no is "+marks);
		System.out.println("City is "+city);
	}
}
