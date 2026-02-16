package com.itp.testor;


import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.itp.beans.WishMessageGenerator;

public class GenerateWishMessageTestor {

  public static void main(String[] args) {

	  FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("C:\\current data\\Spring-core\\Proj-1Dependency_Management_Xml-driven-cfgs\\src\\com\\nt\\cfgs\\applicationContext.xml");
    Object obj = ctx.getBean("wmg");
    
    WishMessageGenerator generator = (WishMessageGenerator)obj;
    String msg = generator.generateWishMessage();
    System.out.println(msg);

  }

}