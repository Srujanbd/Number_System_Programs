package com.oops;

class Container{
	int capacity;
	Container(int arg)
	{
		capacity=arg;
	}
}
public class mainclass19 {
	public static void main(String[] args) {
		
		Container c1=new Container(1000);
		System.out.println(c1.capacity);
		
		Container c2=new Container(2000);
		System.out.println(c2.capacity);
		
		Container c3=new Container(500);
		System.out.println(c3.capacity);
	}

}
