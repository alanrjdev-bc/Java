package collectionlist;

import java.util.ArrayList;
import java.util.List;

public class Personadult {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList();
		list.add(20);
		list.add(34);
		list.add(45);
		list.add(12);
		list.add(22);
		list.add(67);
		list.add(78);
		System.out.println(list.stream().allMatch(a->a>20));
		

	}

}
