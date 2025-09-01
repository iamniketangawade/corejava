package test1;

import java.util.Scanner;

public class countNumberOfdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number ::");

		int number =sc.nextInt();
		
		int i=0;
		int count=0;
		
		while(number>i) {
			number =number/10;
			count ++;
		}
		System.out.println(count);
		
	}	

}
