package com.nt.client;


import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.Flipkart;
import com.nt.ston.Printer;

/**
 * Hello world!
 */
public class SpringBeanScopes {
    public static void main(String[] args) 
    {

    	//create IOC Container
    
    	
    	FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/main/java/com/nt/cfgs/applicationContext.xml");
    	
    	//get the target  Spring bean class
    	
    //	Flipkart fpkt =ctx.getBean("fpkt",Flipkart.class);
    	
    	Flipkart fpkt = ctx.getBean("fpkt",Flipkart.class);
    	Flipkart fpkt1 = ctx.getBean("fpkt",Flipkart.class);
    	
    	
    	
    	String resultMsg = fpkt.Shoping (new String[]{"kurta",	"Paejamma ", "Pathani"," Sumrah","Mishwak","Haleem"},
    									new double [] {2000.0,3000.0,500.0,200.0,150.0,150.0});
    	System.out.println(resultMsg);
    	
    	
    	System.out.println(fpkt.hashCode()+"  "+fpkt1.hashCode());
    	
    	System.out.println("fpkt == fpkt1 ? :-> "+(fpkt == fpkt1));
    	
    	System.out.println("-----------------------------------------------------------------");
    	
    	Printer o1 = ctx.getBean("p1",Printer.class);
    	Printer o2 = ctx.getBean("p2",Printer.class); 
    	
    	System.out.println(o1.hashCode()+" "+o2.hashCode());
    	
    	System.out.println("O1 == O2 ? :->"+(o1 == o2));
    	
    	
    	
    	ctx.close();
    	
    }
}
	