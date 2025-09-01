package javaPrep;

import java.util.Scanner;

class test1{
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int number =sc.nextInt();
		int digit=0;
		int rev=0;
		int i=0;
		
		while(number>i) {
			
			digit =number%10;
			rev =rev *10 +digit;
			number =number/10;
			i++;
		}
		System.out.println(rev);
		
	}
	
	 
}




