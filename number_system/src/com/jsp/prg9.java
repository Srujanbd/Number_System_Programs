package com.jsp;

public class prg9 {
	public static void main(String[] args) {
		
		//check if the number is strong number or not !
		
		int n=145;
	
		if(isstrong(n))
		
			System.out.println("Strong number");
		else
			System.out.println("Not Strong number");
	
	}
	
	public static boolean isstrong(int n)
	{
		int original=n;
		int sum=0;
		
		while(n>0)
		{
			int digit=n%10;
			
			sum=sum+factorial(digit);
			
			n=n/10;
			
		}
		return sum  ==original;
		
		
	}
	public static int factorial(int digit)
	{
		int fact=1;
		for(int i=1;i<=digit;i++)
		{
			fact=fact*i;
		}
		return fact;
	}

}
