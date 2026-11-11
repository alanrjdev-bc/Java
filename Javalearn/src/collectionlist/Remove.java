package collectionlist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Remove {

	public static void main(String[] args) {
		List<String> list=new ArrayList();
		list.add("Alan");
		list.add("Rahul");
		list.add("David");
		list.add("Alex");
		
		Iterator<String> it=list.iterator();
		System.out.println(it.hasNext());
		System.out.println(it.next());
		System.out.println(it.next());
		System.out.println(it.next());
		System.out.println(it.next());
	
		 
		}


}
