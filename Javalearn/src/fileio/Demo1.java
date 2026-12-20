package fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo1 {

	public static void main(String[] args) throws IOException {
		
		File f1=new File("C:\\Users\\alanr\\Desktop\\fileio\\new.txt");
		File f3=new File("C:\\Users\\alanr\\Desktop\\alanbca");
		System.out.println(f3.mkdir());
		if(f1.createNewFile()) {
			System.out.println("created successfully");
		}
		else {
			System.out.println("already exists");
		}
		System.out.println(f1.getName());
		System.out.println(f1.getPath());
		System.out.println(f1.getAbsolutePath());
		System.out.println(f1.length());
		System.out.println(f1.mkdir());
		System.out.println(f1.mkdirs());
		System.out.println(f1.isFile());
		System.out.println(f1.isDirectory());
//		System.out.println(f1.delete());
		
		File f2=new File("C:\\Users\\alanr\\Desktop\\fileio\\java.txt");
		System.out.println(f2.createNewFile());
		System.out.println(f2.getPath());
		System.out.println(f2.canWrite());
		System.out.println(f2.canWrite());
		System.out.println(f2.length());
		System.out.println(f2.exists());
		System.out.println(f2.getName());
//		System.out.println(f2.delete());
	

	
	
	FileOutputStream fo=new FileOutputStream(f1);
	fo.write(65);
	fo.close();
	
	FileInputStream fi=new FileInputStream(f1);
	char i = (char)fi.read();
	System.out.println(i);
	fi.close();
	

}}
