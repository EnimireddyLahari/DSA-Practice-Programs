package com.polymorphism;
//allocateplatform ()
//3763
//6363,based on the coaches ==>coaches>25 allocate different platform
//35663,based on the coaches,based on the type(express,superfast)
//if it is express allocated specail platform
public class Platform {
	public void platform(int trainNum)
	{
		System.out.println("the platform num is:"+trainNum);
	}
	public void platform(int trainNum,int coach)
	
	{
		if(coach>25)
		{
			System.out.println("platform num is:"+6783);
		}
		else
		{
			System.out.println("the platform num is:"+trainNum);
		
			
		}
		
	}
	public void platform(int trainNum,int coach,boolean isExpress)
	
	{
		System.out.println("train Num:"+trainNum);
		System.out.println("number of coaches:"+coach);
		if(isExpress)
		{
			System.out.println("platform num is:"+trainNum);
		}
		
		else if(coach>28)
		{
			System.out.println("the platform num is:"+trainNum);
		
			
		}
		else
		{
			System.out.println("the platform num is:"+3456);
			
		}
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Platform p=new Platform();
		p.platform(75632);
		System.out.println("===============");
		p.platform(7890,20);
		System.out.println("===============");
		p.platform(8723,28,true);
		
		

	}

}
