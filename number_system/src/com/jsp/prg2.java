package com.jsp;

public class prg2 {
	
	public static void main(String[] args) {
		
		//count of odd numbers
		
		int n=12345678;
		System.out.println(countoddnum(n));
	}
	
	public static int countoddnum(int n)
	{
		int count=0;
		while(n>0)
		{
			int digit=n%10;
			if(digit%2==1)
			{
				count++;
			}
			n=n/10;
		}
		return count;
	}

}

