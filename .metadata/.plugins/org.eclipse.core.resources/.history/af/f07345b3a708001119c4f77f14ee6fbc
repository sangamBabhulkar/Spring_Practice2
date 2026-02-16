package com.itp.beans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("sf")
public class SeasonFinder {
  private LocalDate date;
  
  public SeasonFinder()
  {
	  System.out.println("seasonfinder.seasonfiner()");
  }
  @Autowired
  public void setDate(LocalDate date)
  {
	  System.out.println("seasonfinder.setdate()");
	  this.date=date;
  }
  //write business logic
  public String showSeasonName()
  {
	  //get current month value
	  int month = date.getMonthValue();
	  if(month >=3 && month<=6)
	  
		  return "summer season";
		  else if(month>=7 && month <=9)
			  return "rainy season";
		  else
			  return "winter season";
	  
  }
  
}