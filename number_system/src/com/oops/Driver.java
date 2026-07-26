package com.oops;

public class Driver {
	int val;
	{
		System.out.println("executing non-static block");
		val=10;
	}
	public static void main(String[] args) {
		
		System.out.println("Program Start");
		Driver d=new Driver();
		System.out.println(d.val);
		System.out.println("Program ends");
	}

}
