package com.jsp;

public class product {
	public static void main(String[] args) {
		//product of number
		int n=246;
		System.out.println(productofnum(n));
	}
	public static int productofnum(int n)
	{
		int prod =1;
		while(n>0)
		{
			int digit =n%10;
			prod=prod*digit;
			n=n/10;
		}
		return prod;
	}

}
