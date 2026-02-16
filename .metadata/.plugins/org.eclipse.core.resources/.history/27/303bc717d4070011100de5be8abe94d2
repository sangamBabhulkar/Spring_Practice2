package com.itp.testor;


import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.itp.beans.WishMessageGenerator;

public class GenerateWishMessageTestor {

  public static void main(String[] args) {
	  FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/itp/cfgs/applicationContext.xml");
	  
    Object obj = ctx.getBean("wmg");
    
    WishMessageGenerator generator = (WishMessageGenerator)obj;
    String msg = generator.generateWishMessage();
    System.out.println(msg);

  }

}