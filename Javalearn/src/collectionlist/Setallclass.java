package collectionlist;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Setallclass {

	public static void main(String[] args) {
		Set<Integer> list=new HashSet();
		list.add(null);
		list.add(222);
		list.add(223);
		list.add(333);
		list.add(null);
		list.add(456);
		list.add(333);

		
		Iterator<Integer> it=list.iterator();
		while(it.hasNext()) { 
			System.out.println(it.next()); 
		} 
		
		
		Set<String> list1=new LinkedHashSet();
		list1.add("Alan");
		list1.add("maya");
		list1.add("Aleena");
		list1.add(null);
		list1.add("Vishnu");
		list1.add(null);
		list1.add("Alan");
		list1.add("tharun");
		System.out.println(list1);
		
		Set<Integer> list3=new TreeSet();
		list3.add(300);
		list3.add(250);
		list3.add(200);
//		list3.add(null);
		list3.add(150);
		list3.add(100);
		System.out.println(list3);
		
		

	}

}
