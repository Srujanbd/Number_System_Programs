package com.jsp;

public class prg13 {
	public static void main(String[] args) {
		
		//print nth prime number!
		int n=2;
		int num=2;
		int count =0;
		while(count<n)
		{
			if(isprime(num))
			{
				count++;
				if(count==n)
				{
					System.out.println("Nth prime number:"+num);
				}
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
