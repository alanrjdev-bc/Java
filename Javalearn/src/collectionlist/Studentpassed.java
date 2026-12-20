package collectionlist;

import java.util.ArrayList;
import java.util.List;

public class Studentpassed {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList();
		list.add(34);
		list.add(56);
		list.add(45);
		list.add(67);
		list.add(89);
		list.add(26);
		list.add(89);
		
		System.out.println(list.stream().anyMatch(a->a>30));
	
		
	 

	}

}
