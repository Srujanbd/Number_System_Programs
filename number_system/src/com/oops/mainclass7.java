package com.oops;
class employee
{
	int eid;
	double ctc;
	
	void work()
	{
		System.out.println("Employee is working the eid value is :"+eid);
	}
	void meeting() {
		System.out.println("employee in meeting the ctc is :"+ctc);
	}
	
}
public class mainclass7 {
	public static void main(String[] args) {
		
		employee e1=new employee();
		
		e1.eid=101;
		e1.ctc=4.5;
		e1.work();
		e1.meeting();
		System.out.println("-----------------------------------------");
		
employee e2=new employee();
		
		e2.eid=102;
		e2.ctc=3.4;
		e2.work();
		e2.meeting();
		System.out.println("-----------------------------------------");
employee e3=new employee();
		
		e3.eid=103;
		e3.ctc=2.5;
		e3.work();
	
	}

}
