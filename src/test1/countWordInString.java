package test1;

import java.util.Scanner;

public class countWordInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string");
		String s=sc.nextLine();         //Welcome one of java
  		int words=1;
		
		for(int i=0;i<s.length()-1;i++) {
			if((s.charAt(i)==' ') && (s.charAt(i+1)!=' ')) {
				
				words++;
			}
		}
		System.out.println("Character in string ::" + words);
	}

}
