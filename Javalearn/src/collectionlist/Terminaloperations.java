package collectionlist;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Terminaloperations {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList();
		li.add(23);
		li.add(45);
		li.add(34);
		li.add(22);
		li.add(67);
		li.add(48);
		//ToArray
		 Object[] array=li.stream().toArray();
		 for(Object data:array) {
			 System.out.println(data);
		 }
		 //min
		 Optional<Integer> l=li.stream().min((a,b)->a.compareTo(b));
		    if(l.isPresent()) {
		    	System.out.println(l.get());
		    }
         //find First
		    Optional<Integer> find=li.stream().findFirst();
		    System.out.println(find.get());
		    //Find First
		    Optional<Integer> find1=li.stream().findAny();
		    System.out.println(find1.get());
		    //AnyMatch
		    boolean  match=li.stream().anyMatch(a->a>30);
		    System.out.println(match);
		    //All match
		    System.out.println(li.stream().allMatch(c->c>10));
		   //noneMatch
		    System.out.println(li.stream().noneMatch(e->e>2));
		    //reduce
		    Integer reduce =li.stream().reduce(0, (sum,b)->sum+b);
		    
		    li.stream().forEach(System.out::println);
		
		    
		    
		    
		    
		 
		 

	}

}
