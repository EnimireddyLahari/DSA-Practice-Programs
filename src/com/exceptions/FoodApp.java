package com.exceptions;


	class DeliveryServiceUnavaialableException extends Exception
	{
		public DeliveryServiceUnavaialableException(String msg)
		{
			super(msg);
		}
	}
	class Restaurant1{
		String resturantName;
		double deliveryRadius;
		public Restaurant1(String resturantName,double deliveryRadius)
		{
			super();
			this.deliveryRadius=deliveryRadius;
			this.resturantName=resturantName;
			
		}
		public String getResturantName() {
			return resturantName;
		}
		public void setResturantName(String resturantName) {
			this.resturantName = resturantName;
		}
		public double getDeliveryRadius() {
			return deliveryRadius;
		}
		public void setDeliveryRadius(double deliveryRadius) {
			this.deliveryRadius = deliveryRadius;
		}
		
	}
	class DeliveryService
	{
		public void placseOrder(Restaurant1 rest,int costumerDistance)throws DeliveryServiceUnavaialableException
		{
			System.out.println("Restaurant name:"+rest.getResturantName());
			System.out.println("customer rdistance:"+ costumerDistance+"km");
			System.out.println("Max delivery radius:"+rest.getDeliveryRadius()+"km");
			if(costumerDistance>rest.getDeliveryRadius())
			{
				
				throw new DeliveryServiceUnavaialableException("sorry !service is not availabale");
			}
			else
			{
				System.out.println("food delivered Successfully");
			}
		}
	}
	public class FoodApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Restaurant1 restaurant=new Restaurant1 ("chiitigare with natukodi",10);
		DeliveryService d=new DeliveryService();
		
	}

}
