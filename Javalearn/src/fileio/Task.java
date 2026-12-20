package fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Task {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		File fo=new File("C:\\Users\\alanr\\Desktop\\java8\\task.txt");
		fo.exists();
		String st= "";
		int r=0;
		try(FileInputStream fd=new FileInputStream(fo)){
			while((r=fd.read())!=-1) {
				st+=(char)r;
			}
			System.out.println(st);
			
		}
		File fr=new File("C:\\Users\\alanr\\Desktop\\java8\\copy1.txt");
		fr.createNewFile();
		try(FileOutputStream copy=new FileOutputStream(fo)){
			
		}
	}

}
