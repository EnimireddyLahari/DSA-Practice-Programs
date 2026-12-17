package com.exceptions;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter frst number:");
		int num1=sc.nextInt();
		System.out.println("enter second number:");
		int num2=sc.nextInt();
		try {
			int res=num1/num2;
			System.out.println("result:"+res);
		}
		catch(Exception e)
		{
			System.out.println("dont enter zero in denominator");
		}
		finally {
			System.out.println("always executed to close connections");
		}
		
		System.out.println("remanining code...");

	}

}
