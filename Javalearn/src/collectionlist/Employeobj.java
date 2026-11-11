package collectionlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Employeobj {

	public static void main(String[] args) {
		Employe obj=new Employe("Alan",22,23400);
		Employe obj1=new Employe("Aleena",21,23500);
		Employe obj2=new Employe("Aby",24,34500);
		
		List<Employe> list=new ArrayList();
		list.add(obj);
		list.add(obj1);
		list.add(obj2);
		
		Collections.sort(list);
		for(Employe data : list) {
			System.out.println(data);
		}
		
		
		
		
		
			}

}
