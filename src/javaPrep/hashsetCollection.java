package javaPrep;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class hashsetCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Declaration
		HashSet myset= new HashSet();
		//Set myset =new HashSet();
		//HashSet<String> myset =new HashSet<String>();
		
		
		//Adding element in hashset
		myset.add(100);
		myset.add(100);
		myset.add(10.5);
		myset.add("Welcome");
		myset.add('A');
		myset.add(true);
		myset.add(null);
		myset.add(null);
		
		System.out.println(myset); //Insertion order not preserved,Duplicate not allowed,null value not allowed only....only single null allowed. 
		
		
		//Removing element
		myset.remove(10.5); //not an index ::directly pass the value.
		System.out.println(myset);
		
		//Insertion is not possible in hashset
		
		//Access specific element- Not possible
		
		//there is work around 
		ArrayList al =new ArrayList(myset);
		System.out.println(al);
		System.out.println(al.get(2)); 
		
		//Using looping statment
		//Read all element using for..each
		for(Object list :myset) {
			System.out.println(list);
		}
		
		Iterator it =myset.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	}

}
