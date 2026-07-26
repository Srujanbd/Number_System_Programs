package com.jsp;

public class prg23 {
	public static void main(String[] args) {
		
		int n=25;
		if(isautomorphic(n))
		{
			System.out.println("its Automorphic");
		}
		else
		{
			System.out.println("NOt automorphic");
		}
	}
	public static boolean isautomorphic(int n)
	{
		String str="";
		int org=n;
		int sq=n*n;
		int count=isCount(n);
		int z=sq;
		
		while(count>0)
		{
			int st=z%10;
			str=st+str;
			
			z=z/10;
			count--;
		}
		int last=Integer.parseInt(str);
		return org == last;
		
		
	}
	public static int isCount(int p)
	{
		int count=0;
		while(p>0)
		{
			int digit=p%10;
			count++;
			p=p/10;
		}
		return count;
	}

}
