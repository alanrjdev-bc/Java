package collectionlist;

import java.util.ArrayList;
import java.util.List;

public class Negativenumber {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList();
		list.add(-20);
		list.add(34);
		list.add(45);
		list.add(98);
		list.add(67);
		list.add(67);
		list.add(78);
		System.out.println(list.stream().noneMatch(s->s<0));

	}

}
