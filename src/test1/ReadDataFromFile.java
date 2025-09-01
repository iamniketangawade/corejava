package test1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadDataFromFile {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		//Approch 1 ::
		/*
		FileReader file =new FileReader("C:\\automation\\Test.txt"); //Create file reader access file
		BufferedReader br =new BufferedReader(file);  //Read data inside file
		
		String str;
		while((str=br.readLine()) != null) {
			System.out.println(str);
		}
		br.close();
		*/
		
		File file =new File("C:\\automation\\Test.txt");
		Scanner sc= new Scanner(file);
		
		sc.useDelimiter("\\Z");
		System.out.println(sc.next());


}}