package collectionlist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Listthree {

	public static void main(String[] args) {
		List<String> list=new ArrayList();
    	list.add("123");
	    list.add("name");
		list.add("hello");
		List<Integer> list1=new LinkedList();
		list1.add(33);
		list1.add(34);
		list1.add(35);
		
		Iterator<String> it=list.iterator();
		Iterator<Integer> itt=list1.iterator();
		while(it.hasNext()) {   
			System.out.println(it.next() + (itt.next()));
		}
		
    	List<String> list2=new ArrayList();
		list2.add("Hello");
		list2.add("my");
		list2.add("name");
		list2.add("Alan");
		
		
		ListIterator<String> li=list2.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
			li.set("abc");
		}
		
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}
		
		
		
	    
		
		
		
		
		

	}

}
