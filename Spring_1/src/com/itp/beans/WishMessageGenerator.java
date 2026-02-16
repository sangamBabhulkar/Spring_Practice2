package com.itp.beans;

import java.time.LocalDate;

public class WishMessageGenerator {
  private LocalDate date;
  
  public WishMessageGenerator()
  {
    System.out.println("WishMessageGenerator.wishMessageGenerator()");
  }
  
  public void setTime(LocalDate date)
  {
    System.out.println("WishMessageGenerator.setTime()"); 
    this.date = date;
  }
  
  public String generateWishMessage()
  {
    System.out.println("WishMessageGenerator.generateWishMessage()");
    
    int month = date.getMonthValue();
    
    if(month == 12 || month == 2)
    {
      return "Winter";
    }
    
    else if(month == 3 || month == 5)
    {
      return "Spring";
    }
    else if(month == 6 || month == 8) 
    {
      return "Summer";
    }
    return "Fall";
  }
}