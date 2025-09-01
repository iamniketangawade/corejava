package test1;

import java.util.Scanner;

public class CountOfSumDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int number =sc.nextInt();
		
		int digit=0;
		int sum=0;
		while(number>0) {
			digit=number%10;
			sum= sum+digit;
			number=number/10;
		}
		System.out.println(sum);
		
		
	}

}
