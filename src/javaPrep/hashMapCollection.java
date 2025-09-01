package javaPrep;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class hashMapCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Declaration
		//HashMap hm =new HashMap();
		
		HashMap<Integer, String> hm =new HashMap<Integer, String>();
	//	Map<Integer, String> ma =new HashMap<Integer, String>();
		
		
		hm.put(101, "Shyam");
		hm.put(102, "Ganesh");
		hm.put(103, "Ram");
		hm.put(104, "Shyam");
		hm.put(102, "David");
		hm.put(103, "Ram");
		
		System.out.println(hm); //{101=Shyam, 102=David, 103=Ram, 104=Shyam}
		//size
		System.out.println(hm.size());
		//Remove
		hm.remove(103); //Pass key of the pair
		System.out.println(hm);
		
		//access of the particular key
		hm.get(102); //Pass key
		
		//get all keys from hashmap
		System.out.println(hm.keySet());
		//value all keys from hashmap
		System.out.println(hm.values());
		
		//both key and values
		System.out.println(hm.entrySet());
		
		//reading data from hashmap
		// for each loop
		for(int k:hm.keySet()) { //reading keys 
			
			System.out.println(k +" "+hm.get(k));
		}
		
		System.out.println("-------------------------------------------------");.
	
		//Using iterator
		Iterator<Entry<Integer, String>> it=hm.entrySet().iterator();
		while(it.hasNext()) {
			Entry<Integer, String> entry =it.next();
			System.out.println(entry.getKey() +" "+entry.getValue());
		}
		
		//clear
		hm.clear();
		System.out.println(hm.isEmpty());
		
		
		
		
		
	}

}
