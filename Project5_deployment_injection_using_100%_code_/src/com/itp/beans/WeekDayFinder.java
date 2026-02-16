package com.itp.beans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wdf")
public class WeekDayFinder {
	//has a property
	@Autowired
  private LocalDate date;
  
  public WeekDayFinder()
  {
	  System.out.println("WeekDayFinder.WeekDayFinder()");
  }
  
  //write business logic
  public String showGreetingMessage(String user)
  {
	  //get current weekdayValue value
	  int wno= date.getDayOfWeek().getValue();//
	  //generate wish message
	  if( wno>=1 && wno<=5)
	  
		  return "happy working dat"+user;
		  
		  else
			  return "happy weekend enjoy your day"+user;
	  
  }
  
}