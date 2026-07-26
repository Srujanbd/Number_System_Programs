package com.jsp;

public class prg17 {
	public static void main(String[] args) {
		
		//decimal to octal conversion
		
	int dec=75;
	System.out.println(decToOct(dec));
}

public static String decToOct(int dec) {
	String octal="";
	while(dec>0)
	{
		int rem=dec%8;
		octal=rem+octal;
		dec=dec/8;
	}
	return octal;
	}

}
	