package com.itp.beans;

import java.time.LocalTime;

public class WishMessageGenerator {
  private LocalTime time;
  
  public WishMessageGenerator()
  {
    System.out.println("WishMessageGenerator.wishMessageGenerator()");
  }
  
  public void setTime(LocalTime time)
  {
    System.out.println("WishMessageGenerator.setTime()"); 
    this.time = time;
  }
  
  public String generateWishMessage()
  {
    System.out.println("WishMessageGenerator.generateWishMessage()");
    
    int hour = time.getHour();
    
    if(hour < 12)
    {
      return "Breakfast";
    }
    
    else if(hour < 16)
    {
      return "Lunch";
    }
    else if(hour < 20) 
    {
      return "Snacks";
    }
    return "Dinner";
  }
}