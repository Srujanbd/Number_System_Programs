package com.jsp;

public class prg10 {
	public static void main(String[] args) {
		
		//print 1 to 100  prime numbers

		for (int i = 1; i <= 100; i++) {
			if (isprime(i)) {
				System.out.println(i);
			}
		}

	}  

	public static boolean isprime(int n) {

		if (n <= 1)
			return false;

		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0)

				return false;
		}
		return true;
	}

}
