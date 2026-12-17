package com.polymorphism;

public class Calculator {
	public void addition(int a,int b,int c)
	{
		System.out.println("addition of three numbers:"+(a+b+c));
	}
	public void addition(int a,int b)
	{
		System.out.println("addition of two numbers:"+(a+b));
	}
	public void addition(float a,int b,int c)
	{
		System.out.println("addition of three numbers:"+(a+b+c));
	}
	public void addition(float a,float b)
	{
		System.out.println("addition of two numbers:"+(a+b));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c=new Calculator();
		c.addition(10, 20);
		c.addition(10, 20,30);
		c.addition(10.2f, 20);
		c.addition(30.f, 20.f);
		c.addition(10.9f, 20,40);
		c.addition('A', 'B');//type promotion
		
		

	}

}
