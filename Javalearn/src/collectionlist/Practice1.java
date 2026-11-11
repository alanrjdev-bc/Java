package collectionlist;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.List;

public class Practice1 {

	public static void main(String[] args) {
		
		List<String> list=new ArrayList();
		list.add("My");
		list.add("Name");
		list.add("is");
		list.add("Alan");
		List<String> list2=new LinkedList();
		list2.add("My");
		list2.add("Name");
		list2.add("Is");
		list2.add("Alan");
		System.out.println(list); 
//		System.out.println(list.remove(3));
		System.out.println(list.size());
		System.out.println(list.equals(list2));
		System.out.println(list.isEmpty());
		System.out.println(list2);
		
		
		Iterator<String> it=list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		 
		
		

	}

}
