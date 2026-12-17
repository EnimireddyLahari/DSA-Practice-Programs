package com.exceptions;

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int arr[]=new int[5];
			arr[4]=90/10;//right to left execution
			String s="123";
			int val=Integer.parseInt(s);
			System.out.println(s.length());
			int index=s.charAt(1);
			Object obj="hell";
			Integer data=(Integer)obj;
			System.out.println("no errors:"+val+" "+index+" "+obj+" "+s);
		}catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("array is out of bound");
		}
		catch(NumberFormatException e)
		{
			System.out.println("cant conver string to number");
		}
		catch(ArithmeticException e)
		{
			System.out.println("dont enter denominator as zero");
		}
		catch(NullPointerException e)
		{
			System.out.println("cant find length to the null");
		}
		catch(ClassCastException e)
		{
			System.out.println("cant typecast the object");
		}
		catch(StringIndexOutOfBoundsException e)
		
		{
			System.out.println("string is out of bound Ecxeption");
		}
		catch (Exception e)
		{
			System.out.println("main exception");
			System.out.println(e.getStackTrace());
		}
		finally {
			System.out.println("remaining code");
		}

	}

}
