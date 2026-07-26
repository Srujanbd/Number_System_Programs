package com.jsp;

public class prg1 {
	
	public static void main(String[] args) {
		
		//sum of odd number
		
		int n=123;
		System.out.println(sumofeven(n));
	}
	
	public static int sumofeven(int n)
	{
		int sum=0;
		while(n>0)
		{
			int digit=n%10;
			if(digit%2==0)
			{
				sum=sum+digit;
			}
			n=n/10;
		}
		return sum;
	}

}
