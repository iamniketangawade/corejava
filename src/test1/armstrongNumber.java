package test1;

import java.util.Scanner;

public class armstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc  =new Scanner(System.in);
		System.out.println("Enter the Number ::");
		int number =sc.nextInt();
		
		int orginal =number;
		
		int digit =0;
		int arm=0;
		int add=0;
		int len =String.valueOf(number).length();
		while(number>0) {
			digit =number%10;
			arm= (int) Math.pow(digit, len);
			add =add+arm;
			number =number/10;
			
		}System.out.println(add);
		System.out.println(orginal);
		
		if(orginal ==add) {
			System.out.println("Number is armstrong");
		}
		else {
			System.out.println("Number is not armstrong");
		}
		
		
	}
		
	}
