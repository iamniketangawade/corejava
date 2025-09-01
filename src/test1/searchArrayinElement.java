package test1;

import java.util.Scanner;

public class searchArrayinElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {10,20,30,40,50,60,70};
	
		Scanner sc= new Scanner(System.in); 
		boolean flag=false;
		System.out.println("Enter number u want to search ::");
		int search =sc.nextInt();
		
		for(int i=0;i<=a.length-1;i++) {
			
			if(search==a[i]) {
				System.out.println(search + "number is in array");
				flag=true;
				break;
			}
		}
		if(flag==false) {
		System.out.println(search + "number not in array");	
		}
	}

}
