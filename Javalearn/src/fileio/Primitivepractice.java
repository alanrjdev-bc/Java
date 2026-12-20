package fileio;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Primitivepractice {

	public static void main(String[] args) throws FileNotFoundException, IOException  {
		File fl=new File("C:\\Users\\alanr\\Desktop\\java8\\java1.txt");
		try(FileOutputStream fo=new FileOutputStream(fl);
				DataOutputStream fh=new DataOutputStream(fo)){
			fh.writeInt(23);
			fh.writeChar('a');
			fh.writeBoolean(false);
			fh.writeLong(1234455555);
			
		}
		
		try(FileInputStream fk=new FileInputStream(fl);
				DataInputStream back=new DataInputStream(fk)){
			
			System.out.println(back.readInt());
			back.readChar();
			back.readBoolean();
			back.readLong();
			
		}

	}

}
