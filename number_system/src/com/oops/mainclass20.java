package com.oops;


class Contact
{
	String name;
	long number;
	Contact( String arg1,long arg2)
	{
		name=arg1;
		number=arg2;
		
	}
}
public class mainclass20 {
	public static void main(String[] args) {
		
		Contact c1=new Contact("srujan",4569774578L);
		System.out.println("Name:"+c1.name+"Number:"+c1.number);
		
		Contact c2=new Contact("prajwal",456945578L);
		System.out.println("Name:"+c2.name+"Number:"+c2.number);
		
		Contact c3=new Contact("Jeevan",786945578L);
		System.out.println("Name:"+c3.name+"Number:"+c3.number);
	}

}
