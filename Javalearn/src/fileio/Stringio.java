package fileio;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Stringio {

	public static void main(String[] args) throws IOException {
		File f=new File("C:\\Users\\alanr\\Desktop\\java8\\java1.txt");
		System.out.println(f.createNewFile());
		try(FileOutputStream fo=new FileOutputStream(f);
				BufferedOutputStream fg=new BufferedOutputStream(fo)){
			String d="Hello";
			byte[] arr=d.getBytes();
			fg.write(arr);
		}
		try(FileInputStream gh=new FileInputStream(f);
				BufferedInputStream gj=new BufferedInputStream(gh)){
			int h;
			while((h=gj.read())!=-1) {
				System.out.print((char)h);
			}
			
		}

	}

}
