package javaPrep;

import java.lang.reflect.Array;
import java.util.Arrays;

public class sortingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		int a[] = {100,600,200,400,500};
		String c[] = {"ABC", "XYZ","SSS","zzz"};
		
		for (int value :a) {
			System.out.println(value);
		}
		
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(c);
		System.out.println(Arrays.toString(c));
		
	}

}
