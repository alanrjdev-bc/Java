package fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Studentobj {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		Student obj=new Student("Alan",12002,4,3,"Panavilla");
		Student obj1=new Student("Aleena",12003,3,2,"Sreekariyam");
		File n=new File("C:\\Users\\alanr\\Desktop\\java8\\java2.txt");
		try(FileOutputStream fl=new FileOutputStream(n);
				ObjectOutputStream fo=new ObjectOutputStream(fl) ){
			fo.writeObject(obj);
			fo.writeObject(obj1);
		}
		try(FileInputStream f2=new FileInputStream(n);
				ObjectInputStream fr=new ObjectInputStream(f2)){
			Student oi=(Student) fr.readObject();
			Student oj=(Student) fr.readObject();
			System.out.println(oi);
			System.out.println(oj);
			
		}

	}

}
