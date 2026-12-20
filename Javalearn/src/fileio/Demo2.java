package fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


public class Demo2 {

	public static void main(String[] args) throws IOException {
	File fe=new File("C:\\Users\\alanr\\Desktop\\fileio\\java1.txt");
	System.out.println(fe.createNewFile());
	FileOutputStream fil=new FileOutputStream(fe);
	fil.write(87);
	fil.close();
	
	FileInputStream fi=new FileInputStream(fe);
	char g=(char)fi.read();
	System.out.println(g);
	fi.close();
	

	

	}

}
