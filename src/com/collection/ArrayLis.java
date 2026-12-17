package com.collection;
import java.lang.*;
import java.util.ArrayList;
public class ArrayLis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList al=new ArrayList();
		al.add(34);
		al.add(null);
		al.add("keerthi");
	    al.add('h');
	    al.add(true);
		al.add(345.89);
		al.add("suresh");
		al.add(304.74);
		System.out.println(al);
		System.out.println(al.get(3));
		System.out.println(al.contains("keerthi suresh"));
		System.out.println(al.isEmpty());
		System.out.println(al.remove(2));
	    System.out.println(al);
	    System.out.println(al.set(2, "chinnu"));
	    System.out.println(al);	
	    System.out.println();
		ArrayList al1=new ArrayList();
		al1.add(null);
		al1.add("keerthi");
		al1.add(783);
		al1.add("34");
		al1.add("suresh");
		al.add(true);
		al.add(al1);
		System.out.println(al1);
		System.out.println();
		al.addAll(al1);
		System.out.println(al);
		System.out.println();
		al.retainAll(al1);
		System.out.println(al);
		ArrayList al2=new ArrayList();
		for(int i=0;i<=10;i++)
		{
			al2.add(i);
		}
		for(int i=0;i<al2.size();i++)
		{
			System.out.println(al2.get(i)+" ");
		}
		for(Object num:al2)
		{
			Integer i=(Integer)num;
			if(i%2!=0)
			{
				System.out.println(i);
			}
		}
		

	}

}
