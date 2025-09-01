package test1;

import java.util.Arrays;

public class reverseStringEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String s ="Java is program";
		 String sc[] =s.split(" ");
		 
		 String add="";
		 
		 for(String w:sc) {
			 String rev="";
		 for(int i=w.length()-1;i>=0;i--) {
			 rev= rev +w.charAt(i);
		 }
		 add=add+rev + " ";
		 }
		 System.out.println(add);
		 
		 
		
	}

}
