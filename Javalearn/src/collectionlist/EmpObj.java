package collectionlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmpObj {

	public static void main(String[] args) {
		Employe1 obj=new Employe1("Alan",12005);
		Employe1 obj1=new Employe1("Kiran",12001);
		Employe1 obj2=new Employe1("Benoy",12003);
		
		List<Employe1> list=new ArrayList();
		list.add(obj);
		list.add(obj1);
		list.add(obj2);
		System.out.println(list);
		Collections.sort(list,new Empidasc());
		System.out.println(list);
	
		
		

	}

}
