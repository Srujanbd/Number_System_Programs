
package com.jsp;

public class prg7 {
	public static void main(String[] args) {
		
		//Reverse digit
		
		int n=12345;
		System.out.println(reverse(n));
		
	}
	
	public static int reverse(int n)
	{
		int rev=0;
		
		while(n>0)
		{
			int digit = n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		
		return rev;
	}

}
