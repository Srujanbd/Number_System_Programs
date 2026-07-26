package com.jsp;

public class prg19 {
	public static void main(String[] args) {
		//binary to decimal conversion

		        int binary = 1010;  
		        
		        int result = convertToDecimal(binary);
		        System.out.println("Decimal value: " + result);
		    }

		    
		    public static int convertToDecimal(int binary) {
		        int decimal = 0;
		        int p = 0;   

		        while (binary > 0) {
		            int digit = binary % 10;
		            int pow =(int)Math.pow(2, p);

		            decimal = decimal + digit *pow;

		           
		            binary = binary / 10;
		            p++;
		        }

		        return decimal;
		    }
		}
