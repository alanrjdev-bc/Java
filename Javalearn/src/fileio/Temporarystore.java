package fileio;

import java.io.StringReader;
import java.io.StringWriter;

public class Temporarystore {

	public static void main(String[] args) {
		StringWriter sr=new StringWriter();
		sr.write("MY");
		sr.write(" Name");
		sr.write(" is Alan");
		System.out.println(sr.toString());
		
		StringReader se=new StringReader(sr.toString());
	
	}
	

}
