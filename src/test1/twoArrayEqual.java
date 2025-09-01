package test1;

import java.lang.reflect.Array;
import java.util.Arrays;

public class twoArrayEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a= {1,2,3,4,5};
		int[] b= {1,2,3,4,5};
		
		//Apporch 1
		/*
		boolean status=Arrays.equals(a, b);
		if(status==true) { System.out.println("Arrays are equals");}
		else {System.out.println("Array are not equal");}
		*/
		
		//Approch2
		boolean status =true;
		if(a.length ==b.length) {
			for(int i=0;i<a.length;i++) {
				a[i] = b[i];
				status  =false;
			
			}
		}
		else {
			status=false;
			
		}
		if(status==true)
		{
			System.out.println("Array are equal");
		}
		else {
			System.out.println("Array are not equal");
		}
		
	}

}
