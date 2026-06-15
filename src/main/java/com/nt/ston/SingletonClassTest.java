package com.nt.ston;

public class SingletonClassTest {

	public static void main(String[] args) {
		// get accesc object
		Printer p1 = Printer.getInstance();
		Printer p2 = Printer.getInstance();
		
		System.out.println(p1.hashCode()+"  "+p2.hashCode());
		
		System.out.println(" p1 == p2 ? :: "+(p1 == p2));
	}
}

