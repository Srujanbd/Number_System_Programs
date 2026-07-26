package com.oops;


class Email{
	
	String from;
	String to;
	void send() {
		System.out.println("sending Email to : "+to);
	}
	void read() {
		System.out.println("Reading Email from : "+from);
	}
}
public class mainclass10 {
	public static void main(String[] args) {
		
		Email e1 =new Email();
		e1.from ="srujan@gmail.com";
		e1.to="prajwal@gmail.com";
		e1.send();
		e1.read();
		System.out.println("----------------------------------");
		
		Email e2 =new Email();
		e2.from ="sanjith@gmail.com";
		e2.to="hrithik@gmail.com";
		e2.read();
		e2.send();
	}

}
