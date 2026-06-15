package com.nt.ston;

public class Printer {
	//Static valriable to hold single object 
	private static Printer INTANCE;
	
	
	
	private Printer()
	{
		System.out.println("Printer :: 0 - param contructore");
	}
	
	// public  static  factory  methode having singletime log
	
	public static Printer getInstance()
	{
		// singletone logic
		if (INTANCE == null) {
			INTANCE = new Printer();
						
		}
		return INTANCE;
	}
	

}
