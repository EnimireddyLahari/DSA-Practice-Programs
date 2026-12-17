package com.exceptions;
//craeate exception class
class InvalidAgeException extends Exception
{
	public InvalidAgeException(String msg)
	{
		super(msg);
	}
}
class StudentService
{
	public void validAge(int age)throws InvalidAgeException
	{
		if(age<18)
		{
			throw new InvalidAgeException("you are not eligible registration "+" "+age);
		}
		else
		{
			System.out.println("Registration completed Successfully");
		}
	}
	
	
}
public class Registration {
	public static void main(String[] args) {
		StudentService ss=new StudentService();
		try {
			ss.validAge(22);
			
		}
		catch(InvalidAgeException e)
		{
			System.out.println("registraton failed:"+e.getMessage());
			
		}
		System.out.println("welcome again...application continues.....");
	}

}
