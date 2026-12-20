package collectionlist;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Maximum {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList();
		li.add(23);
		li.add(45);
		li.add(34);
		li.add(22);
		li.add(67);
		li.add(48);
		Optional<Integer> l=li.stream().max((a,b)->a.compareTo(b));
	    if(l.isPresent()) {
	    	System.out.println(l.get());
	    }

	}

}
