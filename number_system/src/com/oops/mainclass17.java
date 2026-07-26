package com.oops;

class Alpha
{
	int x;
	Alpha()
	{
		System.out.println("Alpha() constructor...");
		x=100;
	}
}
public class mainclass17 {
	public static void main(String[] args) {
		
		Alpha ref=new Alpha();
		System.out.println(ref.x);
	}

}
