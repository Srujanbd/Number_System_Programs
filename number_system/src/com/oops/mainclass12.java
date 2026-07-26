package com.oops;
class Actor{
	void acting() {
		System.out.println("Actor is Acting....");
	}
}
public class mainclass12 {
	public static void main(String[] args) {
		
		Actor a1=new Actor();
		System.out.println(a1);
		a1.acting();
		System.out.println("----------------------");
		Actor a2=null;
		System.out.println(a1);
		a2.acting();

	}
}
