package javaPrep;

public class stringMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Welcome";
		String d ="Welcome";
		
		//equal
		System.out.println(s.equals(d));
		System.out.println(s.equals("WelcoMe"));
		System.out.println(s.equalsIgnoreCase("WelcoMe"));
		
		//replace()
		String s1 ="welcome to jeve windowee pythonee";
		
		//System.out.println(s1.replace('e', 'a'));
		
		System.out.println(s1.substring(0, 4));
		
		
		String a="abcaacc";
		System.out.println(a.replace('a','x').replace('c','y'));
		
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		
		//split()
		String usermail ="niketan.gawade@gmail.com";
		
		int i =usermail.split("@");
		System.out.println(i[0]);
		System.out.println(i[1]);
		
		String amount ="$15,20,55";
		System.out.println(amount.replace("$", "").replace(",", ""));
	
	
		String so="abc,123@xyz";
		
		String arr1[] =so.split(",");
		String arr2[] =arr1[1].split("@");
		System.out.println(arr1[0]);
		
		System.out.println(arr2[0]);
		System.out.println(arr2[1]);
		
		

		//how to reverse a string
		
		String ma ="Ferraai";
		
		System.out.println(ma.length());
		
		for(int q=ma.length()-1;q>=ma.length()-1;q--) {
			System.out.println(ma.charAt(q));
		}
		
		
		//String -Immutable ,cannot change
		String st= "Welcome Java";
		st.concat("in python");
		//System.out.println(st);
		
		
	//Stringbuffer -mutable
		StringBuffer sb= new StringBuffer("Hi java");
		sb.append(" in Python");
		System.out.println(sb);
		
		
		//String Builder-mutable
		StringBuffer se= new StringBuffer("hello world");
		se.append(" in my world");
		System.out.println(se);
		
	
		
	
	}

}
