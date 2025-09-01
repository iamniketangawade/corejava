package test1;



public class test {
	public static void main(String[] args) {
	
		String s="Java hello";
		
		System.out.println(s.length());
		String add="";
		for(int i=s.length()-1; i>=0;i--) {
			
			add =add+s.charAt(i);
			
		}
		System.out.println(add);
	}
}