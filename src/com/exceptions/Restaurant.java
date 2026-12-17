package com.exceptions;
class InvalidException extends Exception
{
	public InvalidException(String msg)
	{
		super(msg);
	}
}
class FoodService 
{
	public void food(String restName,int distance) throws InvalidException
	{
		if(distance>5)
		{
			throw new InvalidException(restName+" "+" delivery is unavailabale");
		}
		else
		{
			System.out.println("order confirmed");
		}
		
	}
}
public class Restaurant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FoodService fs=new FoodService ();
		try {
			//System.out.println("restaurant name:");
			fs.food("chillis", 5);
		}
		catch(InvalidException e){
			System.out.println("delivery unavailable:"+e.getMessage());
		}
		

	}

}
