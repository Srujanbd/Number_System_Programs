package com.oops;

public class prg4 {
	//non-static intilialization block
	int a;
	{
		a=10;
	}
	public static void main(String[] args) {
		
		prg4 ref=new prg4();
		System.out.println(ref.a);
	}

}
