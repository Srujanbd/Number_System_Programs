package com.oops;

class Bike{
	
	int cc;
	double mileage;
	void drive() {
		System.out.println("Driving bike with cc : "+cc+"  mileage : "+mileage);
	}
}
public class mainclass9 {
	public static void main(String[] args) {
		
		Bike ktm=new Bike();
		ktm.cc=390;
		ktm.mileage=16.5;
		ktm.drive();
		
		Bike Re=new Bike();
		Re.cc=650;
		Re.mileage=9.0;
		Re.drive();
		
		
	}

}
