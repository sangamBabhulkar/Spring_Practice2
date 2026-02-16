package com.itp.beans;

import java.time.LocalTime;


public class WishMessageGenerator {
  private LocalTime time;//has a property
  private int age;
  
  public WishMessageGenerator()
  {
    System.out.println("WishMessageGenerator.wishMessageGenerator()");
  }
  //parameterized constructor for constructor injection
  public WishMessageGenerator(LocalTime time,int age)
  {
	  System.out.println("WishMessageGenerator.WishMessageGenerator()");
	  this.time=time;
	  this.age=age;
  }
  public void setAge(int age)
  {  
	  System.out.println("WishMessageGenerator.Age() ");
	  this.age=age;
  }
  public String generateWishMessage(String userName)
  {
    System.out.println("WishMessageGenerator.generateWishMessage()"+age);
    
    int hour = time.getHour();
    
    if(hour < 12)
    {
      return "Good morning";
    }
    
    else if(hour < 16)
    {
      return "afternoon";
    }
    else if(hour < 20) 
    {
      return "Good evening";
    }
    return "Night";
  }
}