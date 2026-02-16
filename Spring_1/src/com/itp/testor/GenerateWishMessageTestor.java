package com.itp.testor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.beans.WishMessageGenerator;

public class GenerateWishMessageTestor {

  public static void main(String[] args) {
    ApplicationContext ctx = new ClassPathXmlApplicationContext("com/itp/cfgs/applicationContext.xml");
        
    Object obj = ctx.getBean("wmg");
    
    WishMessageGenerator generator = (WishMessageGenerator)obj;
    String msg = generator.generateWishMessage();
    System.out.println(msg);

  }

}