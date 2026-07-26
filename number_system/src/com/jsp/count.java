package com.jsp;

public class count {
	public static void main(String[] args) {
		
		// count the number of digits
		
		int n=123;
		System.out.println(count(n));
	}
	public static int count(int n)
	{
		int res=0;
		while(n>0)
		{
			int digit =n%10;
			res=res+1;// insted of this we use  "count++"
			n=n/10;
		}
		return res;
	}

}
