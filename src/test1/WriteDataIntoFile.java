package test1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.Buffer;
import java.util.Scanner;

public class WriteDataIntoFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileWriter file =new FileWriter("C:\\automation\\Test.txt");
		BufferedWriter br =new BufferedWriter(file);
		
		br.write("Hi welcome to python");
		br.write("Hi welcome to C#");
		br.close();
		
		
		File fl =new File("C:\\automation\\Test.txt");
		Scanner sc =new Scanner(fl);
		sc.useDelimiter("\\Z");
		System.out.println(sc.next());

	
	}

}
