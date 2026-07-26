package com.oops;

public class prg2 {
	//static initialization block
	
	static int x;
	static double y;
	static char z;
	static {
		x=25;
		y=7.3;
		z='J';
	}
public static void main(String[] args) {
	
	System.out.println(prg2.x);
	System.out.println(prg2.y);
	System.out.println(prg2.z);
}
}
