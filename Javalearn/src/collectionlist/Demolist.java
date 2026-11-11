package collectionlist;

import java.util.LinkedList;
import java.util.List;

public class Demolist {

	public static void main(String[] args) {
		List<Object> list1=new LinkedList();
		list1.add("Alan");
		list1.add(23);
		list1.add(23);
		list1.add(17.4);
		list1.add('d');
		list1.add(17.4);
		System.out.println(list1);
		
		List<Object> list2=new LinkedList();
		list2.add("Alan");
		list2.add(23);
		list2.add(23);
		list2.add(17.4);
		list2.add('d');
		list2.add(17.4);
		
		for(Object data:list1) {
			System.out.println(data);
		}
		

		System.out.println(	list1.size());
		System.out.println(list1.contains("Alan"));
		System.out.println(list1.isEmpty());
		System.out.println(list1);
		System.out.println(list1.contains('d'));
		System.out.println(list1.equals(list2));
		System.out.println(list1.add(list2));
		list1.clear(); 
		System.out.println(list1);
		System.out.println();
		
		
		

	}

}
