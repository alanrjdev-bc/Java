package collectionlist;

import java.util.ArrayList;
import java.util.List;

public class Concatinate {

	public static void main(String[] args) {
		List<String> li=new ArrayList();
		li.add("My");
		li.add("name");
		li.add("is");
		li.add("Alan");
		String re=li.stream().reduce("", (a,d)->a.concat(d));
	
	    

	}

}
