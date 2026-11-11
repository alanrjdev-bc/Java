package collectionlist;

import java.util.ArrayList;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		List<Object> list1=new ArrayList();
		list1.add("Alan");
		list1.add(33);
		list1.add(23.4);
		list1.add('d');
		list1.add('d');
		list1.add(true);
		
		List<Object> list2=new ArrayList();
		list2.add("Alan");
		list2.add(33);
		list2.add(23.4);
		list2.add('d');
		list2.add('d');
		list2.add(true);
	
		
		System.out.println(list1);
		System.out.println(	list1.size());
		System.out.println(list1.contains("Alan"));
		System.out.println(list1.remove(2));
		System.out.println(list1.isEmpty());
		System.out.println(list1.equals(list2));
		System.out.println(list1.add(list2));
		list1.clear();
		System.out.println(list1);
		
		
		
	
	}

}
