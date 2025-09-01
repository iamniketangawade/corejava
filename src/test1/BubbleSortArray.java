package test1;

import java.util.Arrays;

public class BubbleSortArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {4,2,1,5,3};
		System.out.println(Arrays.toString(a));
		
		int leng=a.length;
		
		for(int i=0;i<a.length-1;i++) {  //number of passes
			for(int j=0;j<a.length-1;j++) { //iteration each pass
					
				if(a[j]>a[j+1]) {
					int temp =a[j];
					a[j] =a[j+1];
					a[j+1]=temp;		
				}
			}
		}
		System.out.println(Arrays.toString(a));
		
		
	}

}
