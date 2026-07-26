package com.jsp;

public class prg6 {
	public static void main(String[] args) {
		
		//sum of prime number in given digits
		
		int n=2453;
		System.out.println(sumofprimedigit(n));
	}
	public static int sumofprimedigit(int n)
	{
		int sum=0;
		while(n>0)
		{
			int digit=n%10;
			if(digit==2||digit==3||digit==5||digit==7)
			{
				sum=sum+digit;
				
			}
			n=n/10;
		}
		return sum;
	}

}
