package test1;

import java.util.Scanner;

public class Largestof3Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the first number");
		int num1 =sc.nextInt();
		
		Scanner st =new Scanner(System.in);
		System.out.println("Enter the second number");
		int num2 =sc.nextInt();
		
		Scanner sb =new Scanner(System.in);
		System.out.println("Enter the third number");
		int num3 =sc.nextInt();
		
		//Logic 1::
		/*
		if(num1>num2 && num1>num3) {
			System.out.println(num1 +" :: is larger number");
		}
		else if(num2>num1 && num2>num3) {
			System.out.println(num2 +" :: is larger number");
		}
		else {
			System.out.println(num3 +" :: is larger number");
		}
		*/
		//Logic 2::
		//int largest1 =num1>num2?num1:num2;
		//int largest2=num3>largest1 ?num3:largest1;
		//System.err.println(largest2  +":: laragest number");
		
		//logic 3::
		int largest=num3>(num1>num2?num1:num2) ? num3:(num1>num2?num1:num2);
		System.out.println(largest  +":: laragest number");

	}

}
