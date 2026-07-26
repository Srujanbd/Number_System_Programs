package com.jsp;

public class prg5 {
	public static void main(String[] args) {

		int n = 1234;
		System.out.println(sumOfPrime(n));

	}
	
	public static int sumOfPrime(int n) {
		int sum = 0;
		while (n > 0) {
			int digit = n % 10;
			if(isPrime(digit)) {
				sum += digit;
			}
			n /= 10;
		}
		return sum;
	}
	
	public static boolean isPrime(int digit) {
		if(digit < 2) {
			return false;
		}
		for(int i = 2; i <= digit/2 ; i++) {
			if(digit % i == 0) {
				return false;
			}
		}
		return true;
	}
}
