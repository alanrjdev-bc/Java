package fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Readercharstrm {

	public static void main(String[] args) throws IOException {
		File fl=new File("C:\\Users\\alanr\\Desktop\\java8\\java3.txt");
		System.out.println(fl.createNewFile());
		try(FileWriter fr=new FileWriter(fl);
				BufferedWriter f1=new BufferedWriter(fr)){
			f1.write("Hello");
			f1.newLine();
			f1.write("name");
			
			  
				}
		try(FileReader fg=new FileReader(fl);
				BufferedReader f2=new BufferedReader(fg)){
			System.out.println(f2.readLine());
//			System.out.println(f2.readAllLines());
//			System.out.println(f2.readAllAsString());
		}
		

	}

}
