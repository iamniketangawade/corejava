package test1;

import java.util.Scanner;

public class CountNumberOfEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number");
		int number =sc.nextInt();
		
		int digit=0;
		int even_num =0;
		int odd_num=0;
		while(number>0) {
			digit =number%10;
			
			if(number%2 ==0) {
				even_num++;
			}
			else {
				odd_num++;
			}
			
			number= number/10;
		}
		System.out.println(even_num);
		System.out.println(odd_num);
		
		
		
		
	}

}
