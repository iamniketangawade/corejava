package test1;

import java.util.Scanner;

public class reverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number");
		int number =sc.nextInt();
		/*
		int i=0;
		int digit =0;
		int rev =0;
		
		while(number>i) {
			digit =number%10;
			rev =rev*10+digit;
			number=number/10;
			
		}System.out.println(rev);
		*/
		
		/*//StringBuffer
		StringBuffer rev;
		StringBuffer sb =new StringBuffer(String.valueOf(number));
		rev =sb.reverse();
		System.out.println(rev);
		*/
		
		StringBuilder  rev ;
		StringBuilder sbl= new StringBuilder();
		sbl.append(number);
		rev=sbl.reverse();
		System.out.println(rev);
		
	}

}
