package test1;

import java.util.Scanner;

public class palindromeNumberOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the Number");
		int number =sc.nextInt();
		
		int i=0;
		int digit=0;
		int rev = 0;
		int mynum= number;

		while(number>i) {
			digit =number%10;
			rev=rev * 10 +digit;
			number =number/10;
		}
		
		System.out.println(rev);
		if(mynum==rev) {
			  
			System.out.println("Number is palindrome");
		}
		else {
			System.out.println("Number is not palindrome");
		}
	}
}
