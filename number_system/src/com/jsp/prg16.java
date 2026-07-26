package com.jsp;

public class prg16 {
	public static void main(String[] args) {
		
		//decimal to binary conversion
		int dec=18;
		System.out.println(decToBin(dec));
	}
	
	public static String decToBin(int dec) {
		String bin="";
		while(dec>0)
		{
			int rem=dec%2;
			bin=rem+bin;
			dec=dec/2;
		}
		return bin;
		
	}

}
