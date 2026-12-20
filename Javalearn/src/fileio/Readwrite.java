package fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Readwrite {

	public static void main(String[] args) throws IOException {
		File df=new File("C:\\Users\\alanr\\Desktop\\fileio\\java3.txt");
		System.out.println(df.createNewFile());
		
		try(FileOutputStream fo=new FileOutputStream(df)){
			String d="Java io Stream practice";
			byte[] byte1= d.getBytes();
			fo.write(byte1);
		}

	}

}
