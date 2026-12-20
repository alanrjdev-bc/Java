package fileio;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Createfile {

	public static void main(String[] args) throws IOException {
		File fr=new File("C:\\Users\\alanr\\Desktop\\fileio\\practice.txt");
		System.out.println(fr.createNewFile());
        try(FileOutputStream fg=new FileOutputStream(fr);
        		DataOutputStream fv=new DataOutputStream(fg)){
             fv.write(23);
             fv.writeChar('s');
             fv.writeBoolean(false);
             fv.writeLong(234567893);
             fv.writeDouble(23.5);
             fv.writeByte(45);
        }
        try(FileInputStream ft=new FileInputStream(fr);
        		DataInputStream fd=new DataInputStream(ft)){
        	fd.read();
        	fd.readChar();
        	fd.readBoolean();
        	fd.readLong();
        	fd.readDouble();
        	fd.readByte();
        	
        }
	}

}
