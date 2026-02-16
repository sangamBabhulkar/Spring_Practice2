package com.itp.testor;


import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.beans.WishMessageGenerator;

public class GenerateWishMessageTestor {

  public static void main(String[] args) {
   try( ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml")){
        
    
    WishMessageGenerator generator = ctx.getBean("wmg",WishMessageGenerator.class);
    String msg = generator.generateWishMessage("sangam");
    System.out.println(msg);
   }catch(BeansException e) {
	   e.printStackTrace();
    
   }
  }

}