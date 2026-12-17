package com.interfaces;
interface Print{
	void printing ();
	}
interface Scan{
	void Scanning();
}
interface Fax{
	void sendMessage();
}
public class SmartMachine implements Print,Scan,Fax {

	@Override
	public void sendMessage() {
		// TODO Auto-generated method stub
		System.out.println("Fax send message");
		
	}

	@Override
	public void Scanning() {
		// TODO Auto-generated method stub
		System.out.println("Scanning is done");
	}

	@Override
	public void printing() {
		// TODO Auto-generated method stub
		System.out.println("printing file information");
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SmartMachine sm=new SmartMachine();
		sm.sendMessage();
		sm.printing();
		sm.Scanning();
		

	}

	

}
