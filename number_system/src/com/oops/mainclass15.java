package com.oops;

class Demo1
{
	int a=10;
	void test()
	{
		System.out.println("Executing test()...........");
	}
}
public class mainclass15 {
	public static void main(String[] args) {
		
		Demo1 ref=new Demo1();
		System.out.println(ref.a);
		ref.test();
	}

}
