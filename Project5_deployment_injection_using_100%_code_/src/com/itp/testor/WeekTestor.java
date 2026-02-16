package com.itp.testor;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.itp.Appconfig.*;
import com.itp.beans.WeekDayFinder;

public class WeekTestor {

  public static void main(String[] args) {
	  AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
	  WeekDayFinder finder = ctx.getBean("wdf",WeekDayFinder.class);
	  String msg = finder.showGreetingMessage("sangam");
	  System.out.println(msg);
	  ctx.close();
	  
  }

}