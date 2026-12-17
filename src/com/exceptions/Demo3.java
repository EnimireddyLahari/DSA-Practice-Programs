package com.exceptions;
//nested try
public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a=78/3;
			try {
				System.out.println("started");
				int age=89/0;
			}catch(ArithmeticException e)
			{
				System.out.println("dont enter denominator as zero");
			}
			try {
				int dr[]=new int[7];
				dr[7]=78;
			}catch(ArrayIndexOutOfBoundsException e)
			{
				System.out.println("array is out of bound");
			}
			finally {
				
			}
			
		}
		catch(Exception e)
		{
			System.out.println("main exception");
		}
		System.out.println("normal execution");

	}

}
