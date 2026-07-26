package com.jsp;

public class prg14 {
	public static void main(String[] args) {
		//print  nearest prime number!
		
		int n=9;
		System.out.println(nearprime(n));
		
	
	}
	public static int  nearprime(int n)
	{
		int lower=n-1;
		int upper=n+1;
		
		while(true)
		{
			if(isprime(upper)) {
				return upper;
			}
			if(isprime(lower)) {
				return lower;
			}
			
			lower--;
			upper++;
			
		}
	}
	public static boolean isprime(int num)
	{
		if(num<=1)
		return false;
		for(int i=2;i<=num/2;i++)
		{
			if(num%i==0)
				return false;
		}
		return true;
	}

}
