package com.oops;



class student{
	String name;
	double cgpa;
	void study()
	{
		System.out.println(name+"is studying");
	}
	void write() {
		System.out.println(name+"is writting the cgpa is "+cgpa);
		
	}
}
public class mainclass6 {
	public static void main(String[] args) {
		
		student s1=new student();
		s1.name="Rama";
		s1.cgpa=8.5;
		s1.study();
		s1.write();
		System.out.println("--------------------------------");
		student s2=new student();
		s2.name="Sita";
		s2.cgpa=9.5;
		
		s2.write();
		s2.study();
	}

}
