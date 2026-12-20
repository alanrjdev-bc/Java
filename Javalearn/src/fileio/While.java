package fileio;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class While {

	public static void main(String[] args) throws IOException {
		File df=new File("C:\\Users\\alanr\\Desktop\\fileio\\java2.txt");
    	System.out.println(df.createNewFile());
    	
    	try(FileOutputStream fo=new FileOutputStream(df,true);
    			BufferedOutputStream bo=new BufferedOutputStream(fo)){
    		String s="hello world";
    		byte[] bytes = s.getBytes();
    		bo.write(bytes);
    		
    	}
    	try(FileInputStream fi=new FileInputStream(df);
    			BufferedInputStream fe=new BufferedInputStream(fi)){
    		int r;
    		while((r=fe.read())!=-1){
    			System.out.print((char)r);
    		} 
    	}
    	
	}

}
