package fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Employeobj {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		Employe obj=new Employe("Alan",22);
		Employe obj1=new Employe("Rahul",23);
		Employe obj2=new Employe("Veena",28);
		
		File f1=new File("C:\\Users\\alanr\\Desktop\\fileio\\practice1.txt");
		try(FileOutputStream fg=new FileOutputStream(f1);
				ObjectOutputStream fd=new ObjectOutputStream(fg)){
			fd.writeObject(obj);
			fd.writeObject(obj1);
			fd.writeObject(obj2);
			
		}
		try(FileInputStream fs=new FileInputStream(f1);
				ObjectInputStream fl=new ObjectInputStream(fs)){
			 Employe oi=(Employe)fl.readObject();
			 Employe oj=(Employe) fl.readObject();
			 System.out.println(oi);
			 System.out.println(oj);
			 
			
		}
		

	}

}
