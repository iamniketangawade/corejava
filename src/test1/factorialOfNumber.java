package test1;

import java.util.Scanner;

public class factorialOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int number= sc.nextInt();
	
		long fact =1;
		for(int i=number;i>=1;i--) {
			fact=fact*i;
			System.out.println(fact +"="+fact +"*"+i);
		}
		System.out.println(fact);
		
	
	}

}
