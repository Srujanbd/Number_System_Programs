package com.jsp;

public class prg8 {
	public static void main(String[] args) {
		//pallindrome or not
		
		int n=123214;
	
		if(ispalindrome(n))
		
			System.out.println("palindrome");
		else
			System.out.println("Not aPalindrome");
	
	}
	
	public static boolean ispalindrome(int n)
	{
		int original =n;
		int rev=0;
		while(n>0)
		{
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
			
		}
		return rev == original;
		
		
	}

}
