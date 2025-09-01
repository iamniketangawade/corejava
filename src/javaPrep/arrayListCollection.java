package javaPrep;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class arrayListCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Declaration
		//Use hetrogeous data 
		ArrayList mylist =new ArrayList();
		//List mylist =new ArrayList();
		
		//Use homogenus data
		//ArrayList<Integer> mylist= new ArrayList<Integer>();
		//Adding data into arraylist
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Welcome");
		mylist.add('A');
		mylist.add(true);
		mylist.add(null);
		mylist.add(100);
		mylist.add(null);
		
		//Size of array
		System.out.println("Size of an arraylist :: " +mylist.size());
		
		//printing array list
		System.out.println("Size of an arraylist :: " +mylist);
		
		//Remove element from arraylist
		mylist.remove(6); //Here 5 is index of element;
		System.out.println("Size of an arraylist :: " +mylist);
		
		//Insert element in the arrayList
		mylist.add(2, "JAVA");
		System.out.println("Size of an arraylist :: " +mylist);

		//Modify element in the arrayList(Modify/replace/Change)
		mylist.set(2,"Python");
		System.out.println("Size of an arraylist :: " +mylist);
		
		//Access specific element from arrayList
		System.out.println("Size of an arraylist :: " +mylist.get(3));  //3 is index

		//Reading all the element from arrayList
		//Using normal for loop
		for(int i=0;i<mylist.size();i++) {
			//System.out.println(mylist.get(i));
		}
		
		//Using for..each loop
		for(Object list:mylist) {
			//System.out.println(list);
		}
		
		//Using Iterator 
		Iterator list =mylist.iterator();
		
		while(list.hasNext()) {
			System.out.println(list.next());
		}
		
		
		//Checking arraylist is empty or not
		System.out.println("Is arraylist empty ::" + mylist.isEmpty());
		
		//Remove multiple elements from array list
		ArrayList mylist2= new ArrayList();
		mylist2.add(10.5);
		mylist2.add("Welcome");
		mylist2.add('A');
		
		mylist.removeAll(mylist2);
		System.out.println("Size of an arraylist :: " +mylist);
		 
		//remove all elements::     
		mylist.clear();
		System.out.println("Size of an arraylist :: " +mylist);
		System.out.println("Is arraylist empty ::" + mylist.isEmpty());
		
	
	}

}
