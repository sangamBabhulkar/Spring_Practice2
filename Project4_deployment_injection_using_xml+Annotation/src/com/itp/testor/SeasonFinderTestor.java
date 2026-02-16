package com.itp.testor;



import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.beans.SeasonFinder;


public class SeasonFinderTestor {

  public static void main(String[] args) {
    ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
    SeasonFinder finder = ctx.getBean("sf",SeasonFinder.class);    
    
    
   
    String msg = finder.showSeasonName();
    System.out.println("season name is"+msg);
    ctx.close();
  
  }

}