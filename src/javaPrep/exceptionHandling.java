package javaPrep;

import java.util.Scanner;

public class exceptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Un-checked Exception :::
		//How to handle exception
		//example 1::
		/*
		System.out.println("Prog. started...");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		try {
		System.out.println(100/num);  		//divide any number/0 throw arithmetic exception
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
		catch(NumberFormatException e) {
			System.out.println(e.getMessage());
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		*/
	//example 2
		/*
		int a[]= new int[5];
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the position[0-4]");
		int pos=sc.nextInt();
		
		System.out.println("Enter the value");
		int value=sc.nextInt();
		
		a[pos]=value;        //ArrayIndexOutOfBoundsException 
		System.out.println(a[pos]);
		*/
		
		//example3
		/*
		String s="abcd";
		int s1=Integer.parseInt(s);    //java.lang.NumberFormatException: For input string: "abcd" 
		System.out.println(s);  
		*/
		
		//example4
		
		  String s="7";
		  try {
			  System.out.println(s.length());   //java.lang.NullPointerException: Cannot invoke "String.length()"
		}
		catch(ArithmeticException e) {
			System.out.println("catch block handled expection");
			System.out.println(e.getMessage());
		}
		  finally {
			  System.out.println("Final block");
		  }
		  

		System.out.println("Prog. Completed...");
		
		System.out.println("Prog. exited...");
		
	}

}
