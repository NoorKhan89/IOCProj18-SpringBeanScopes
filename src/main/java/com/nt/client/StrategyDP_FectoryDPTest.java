package com.nt.client;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.Flipkart;

/**
 * Hello world!
 */
public class StrategyDP_FectoryDPTest {
    public static void main(String[] args) 
    {

    	//create IOC Container
    	FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/main/java/com/nt/cfgs/applicationContext.xml");
    	//get the target  Spring bean class
    	
    //	Flipkart fpkt =ctx.getBean("fpkt",Flipkart.class);
    	
    	Flipkart fpkt = ctx.getBean("fpkt",Flipkart.class);
    	Flipkart fpkt1 = ctx.getBean("fpkt",Flipkart.class);
    	
    	String resultMsg = fpkt.Shoping (new String[]{"kurta","Paejamma ", "Pathani"," Sumrah","Mishwak","Haleem"},
    									new double [] {2000.0,3000.0,500.0,200.0,150.0,150.0});
    	System.out.println(resultMsg);
    	
    	
    	System.out.println(fpkt.hashCode()+"  "+fpkt1.hashCode());
    	
    	System.out.println("fpkt == fpkt1 ? :-> "+(fpkt == fpkt1));
    	
    	ctx.close();
    	
    }
}
	