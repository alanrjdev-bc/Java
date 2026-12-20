package collectionlist;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Even {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList();
		li.add(23);
		li.add(45);
		li.add(34);
		li.add(22);
		li.add(67);
		li.add(48);
		
		List<Integer> s=li.stream().filter(y->y%2==0).collect(Collectors.toList());
		System.out.println(s);

	}

}
