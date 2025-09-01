package test1;

import java.util.Scanner;

public class palindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the String ::");
		String str =sc.next();
		
		/*
		String org_str=str;
		
		String rev="";
		for(int i=str.length()-1;i>= 0;i--) {
			rev= rev +str.charAt(i);
		}
		System.out.println(rev);
		*/  
		
		StringBuffer rev;
		StringBuffer sb =new StringBuffer(String.valueOf(str));
		rev =sb.reverse();
		System.out.println(rev);
	}

}
