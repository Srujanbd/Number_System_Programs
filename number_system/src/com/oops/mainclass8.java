package com.oops;

class mobile{
	
	String model;
	long imei;
	double price;
	void call() {
		System.out.println("call is : "+model+"   its price is :"+price);
		
	}
	void msg() {
		System.out.println("msg in:  "+model+"   its imei is :"+imei);
	}
}

public class mainclass8 {
	public static void main(String[] args) {
		
	
	mobile m1=new mobile();
	m1.model="S26 UltraPromax";
	m1.imei=3456434L;
	m1.price=1.5;
	m1.call();
	m1.msg();
	System.out.println("-----------------------------------------------");
	
	mobile m2=new mobile();
	m1.model="S26 UltraPromax";
	m1.imei=3456434L;
	m1.price=1.5;
	m1.call();
	m1.msg();
	}

}
