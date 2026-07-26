package com.jsp;

public class prog11 {
	public static void main(String[] args) {
		
		int n=153;
		if(isarmstrong(n))
		{
			System.out.println("Armstrong number");
		}
		else
			System.out.println("not Armstrong num");
		
	}
//	
//	public static boolean isarmstrong(int n)
//	{
//		int sum=0;
//		int count=countdigit(n);
//		int org=n;
//		while(n>0)
//		{
//			
//			sum=sum+power(n%10,count);
//			n=n/10;
//		}
//		return sum==org;
//	}
//	public static int countdigit(int n)
//	{
//		int count =0;
//		while(n>0)
//		{
//			int digit =n%10;
//			count++;
//			n=n/10;
//		}
//		return count;
//	}
//	public static int power(int n,int p)
//	{
//		int pow=1;
//		for(int i=1;i<=p;i++)
//		{
//			pow=pow*n;
//		}
//		return pow;
//		
//	}
	
	
	//alternative good approach;
	
		
		
	
	public static boolean isarmstrong(int n)
	{
		int count=(n+"").length();
		int sum=0,org=n;
		
		while(n>0)
		{
			sum+=Math.pow(n%10, count);
			n=n/10;
		}
		return sum==org;
	}

}
