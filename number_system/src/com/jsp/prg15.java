
package com.jsp;

public class prg15 {
	public static void main(String[] args) {
		
		for(int i=1;i<1000;i++)
		{
			if( ispalindrome(i))
				System.out.println(i);
		}
	}
	public static boolean ispalindrome(int n)
	{
		int rev=0;
		int org=n;
		while(n>0)
		{
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
			
		}
		return rev==org;
	
	}

}
