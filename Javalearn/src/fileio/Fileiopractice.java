package fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Fileiopractice {

	public static void main(String[] args) throws IOException {
		File f=new File("C:\\Users\\alanr\\Desktop\\java8");
		System.out.println(f.mkdir());
		File f1=new File("C:\\Users\\alanr\\Desktop\\java8\\New.txt");
		System.out.println(f1.createNewFile());
		try(FileOutputStream fg=new FileOutputStream(f1)){
			fg.write(65);
		}
		try(FileInputStream fh=new FileInputStream(f1)){
			char g=(char)fh.read();
			System.out.println(g);
		}
		

	}

}
