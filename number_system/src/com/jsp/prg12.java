package com.jsp;

public class prg12 {
	public static void main(String[] args) {
		
		//print n prime numbers;
		int n=10;
		int num=2;
		int count =0;
		while(count<n)
		{
			if(isprime(num))
			{
				System.out.println(num);
				count++;
			}
			num++;
			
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
