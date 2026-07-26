package com.oops;

class Laptop{
	String wallpaper="alia.jpeg";
}

public class mainclass14 {
	public static void main(String[] args) {
		Laptop l1=new Laptop();
		Laptop l2 =l1;
		System.out.println(l1.wallpaper);
		System.out.println(l2.wallpaper);
		l1.wallpaper="Scorlett.jpeg";
		System.out.println(l1.wallpaper);
		System.out.println(l2.wallpaper);
		
		
		
	}

}
