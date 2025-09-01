package test1;

import java.util.Arrays;
import java.util.Scanner;

public class test2   {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	  String s= "java is programming lang";
	  int len =String.valueOf(s).length();
	  
	  for(int i=0;i<len;i++) {
		  
		  char a=s.charAt(i);
		  int afterreplace =s.replaceAll(String.valueOf(a),"").length();
		  System.out.println(s.charAt(i)+ " "+ (len-afterreplace));
  
	  }
	  
	  
	}
		
	}

