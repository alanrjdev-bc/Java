package collectionlist;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Demolistiterator {

	public static void main(String[] args) {
		List<String> list2=new ArrayList();
		list2.add("Hello");
		list2.add("my");
		list2.add("name");
		list2.add("Alan");
		
		
		ListIterator<String> li=list2.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
			li.set("abc");
			li.set("By");
		}
		
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}

	}

}
