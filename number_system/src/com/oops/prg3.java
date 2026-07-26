package com.oops;

public class prg3 {
	// static initialization block
	
	static int num;
	static {
		num=100;
	}
	static {
		num=200;
	}
	static {
		num=300;
	}
	public static void main(String[] args) {
		System.out.println(prg3.num);
	}

}
