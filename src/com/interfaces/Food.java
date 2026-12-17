package com.interfaces;

interface NotificationService{
	public abstract void sendNotification(String username,String msg);
}
class SmsNotification implements NotificationService{

	@Override
	public void sendNotification(String username, String msg) {
		// TODO Auto-generated method stub
		System.out.println("semd sms notification");
		System.out.println("customer name:"+username);
		System.out.println("msg:"+msg);
		System.out.println("sms notification sent succesfully..");
	
	}
}
	class GmailNotification implements NotificationService{

		@Override
		public void sendNotification(String username, String msg) {
			// TODO Auto-generated method stub
			System.out.println("send gamail notification");
			System.out.println("customer name:"+username);
			System.out.println("msg:"+msg);
			System.out.println("gmail notification sent succesfully..");
			
		}
		
	}
	class WhatsappNotification implements  NotificationService{

		@Override
		public void sendNotification(String username, String msg) {
			// TODO Auto-generated method stub
			System.out.println("semd whatsapp notification");
			System.out.println("customer name:"+username);
			System.out.println("msg:"+msg);
			System.out.println("whatsapp notification sent succesfully..");
			
		}
		
	}
public class Food {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NotificationService service;
		service=new SmsNotification();
		service.sendNotification("keerthi","parcle completed ready to delivery");
		System.out.println("---------------------");
		service =new GmailNotification();
		service.sendNotification("Suresh","on transit.......");
		System.out.println("---------------------");
		service =new WhatsappNotification();
		service.sendNotification("ramesh","order delivered");
		

	}

}
