package OOPS.Interface;

import java.util.ArrayList;
import java.util.List;

public class array_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
		List<String> al= new ArrayList<String>();
		
		al.add("Guava");
		al.add("Mango");
		al.add("Apple");
		
		System.out.println(al);
		
		for(String a: al) {
			System.out.println(a);
		}
		al.remove(1);
		System.out.println("After removing: " +al);
	}

}
