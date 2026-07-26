
package com.jsp;

public class prg18 {
	public static void main(String[] args) {
		
		//decimal to hexa conversion
		int n=31;
		System.out.println(ishexadecimal(n));
	}
	public static String ishexadecimal(int n) {
		 
		String hexa="";
		while(n>0)
		{
			int rem=n%16;
			if(rem>9)
			{
				hexa=(char) (rem+55)+hexa;
			}
			else
			{
				hexa=rem+hexa;
				
			}
			
			n=n/16;
		}
		return hexa;
	}

}
