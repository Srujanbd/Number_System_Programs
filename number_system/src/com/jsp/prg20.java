package com.jsp;

public class prg20 {
	public static void main(String[] args) {
		//GCD of given two number
//		
//		int a=36,b=12;
//		int result =gcd(a,b);
//		System.out.println(result);
//	}
//	public static int gcd(int a,int b) {
//		while(b!=0) {
//			int temp=b;
//			b=a%b;
//			a=temp;
//		}
//		return a;
		
		
		// other approach
		
		int n=10,m=1000;
		int gcd=0;
		
		for(int i=1;i<=n && i<=m;i++)
		{
			if(n%i==0 && m%i==0 )
				gcd=i;
		}
		System.out.println(gcd);
		
	}

}
