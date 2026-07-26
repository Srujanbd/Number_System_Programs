package com.oops;

class Beta{
	int p;
	double q;
	char r;
	
	Beta()
	{
		p=25;
		q=7.3;
		r='J';
	}
	
}
public class mainclass18 {

	public static void main(String[] args) {
		
		Beta ref=new Beta();
		System.out.println(ref.p);
		System.out.println(ref.q);
		System.out.println(ref.r);
	}
}
