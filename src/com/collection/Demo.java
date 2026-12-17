package com.collection;
import java.util.ArrayList;
import java.util.Vector;
public class Demo {
	public static void main(String[] args) {
		//ArrayList al=new ArrayLits();
		//LinkedList al=new LinkedList();
		Vector al=new Vector();
		System.out.println("initial size:"+al.size());
		System.out.println("initial capacity:"+al.capacity());
		al.add(23);
		al.add(new Integer(89));
		al.add(null);
		al.add("keerthi");
	    al.add('h');
	    al.add(true);
		al.add(345.89);
		al.add("keerthi");
		al.add('h');
		System.out.println(al.size());
		System.out.println(al.capacity());
	    al.add(true);
		al.add(345.89);
	    System.out.println(al.size());
		System.out.println(al.capacity());
		System.out.println(al);
		
	}

}
