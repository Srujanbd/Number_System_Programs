package com.jsp;

public class prg3 {
	
	public static void main(String[] args) {
		
		//check if the number is SPY number or NOT
		
		int n=123;
		if(isSPY(n)) {
			System.out.println("its SPY number");
		}
		else
		{
			System.out.println("its not a SPY number");
		}
	}
	public static boolean isSPY(int n)
	{
		int sum=0;
		int prod=1;
		while(n>0)
		{
			int digit=n%10;
				sum=sum+digit;
				prod=prod*digit;
			
			n=n/10;
		}
	return sum == prod;
	}

}

