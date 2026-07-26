package com.jsp;

public class prg4 {
	public static void main(String[] args) {
		//neon number or not
		
		int n=9;
		if(isNeon(n))
		{
			System.out.println("Neon number");
		}
		else
			System.out.println("not neon numnber");
		
	}
	public static boolean isNeon(int n)
	{
		int sq=n*n;
		int sum=0;
		while(sq>0)
		{
		int digit =sq%10;
		
		sum=sum+digit;
		sq =sq/10;
	
	}
		
		
	   return n == sum;
}
}
