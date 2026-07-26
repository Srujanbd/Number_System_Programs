package com.jsp;

public class sumofdigits {
	public static void main(String[] args)
	{
		//sum of numbers in a digit;
		int n=234;
		System.out.println(sumofdigit(n));
	}
	
	public static int sumofdigit(int n)
	{
		int sum=0;
		while(n>0)
		{
			int digit=n%10;
			sum=sum+digit;
			n=n/10;
		}
		return sum;
		
	}

}
