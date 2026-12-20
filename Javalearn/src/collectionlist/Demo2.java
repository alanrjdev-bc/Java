package collectionlist;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Demo2 {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList();
		list.add(20);
		list.add(34);
		list.add(45);
		list.add(98);
		list.add(67);
		list.add(67);
		list.add(78);
		//ToArray
		Object[] arr=list.stream().toArray();
		list.stream().forEach(System.out::println);
		
		Optional<Integer> li=list.stream().min((a,b)->a.compareTo(b));
		System.out.println("Min :  "+ li.get());
		
		Optional<Integer> lk=list.stream().max((a,b)->a.compareTo(b));
		System.out.println(lk);
		
		Optional<Integer> lm=list.stream().findAny();
		System.out.println(lm);
		
		Optional<Integer> lb=list.stream().findFirst();
		System.out.println(lb);
		
		 boolean ls=list.stream().anyMatch(a->a>30);
		 System.out.println(ls);
		 
		 System.out.println(list.stream().allMatch(s->s>10));
		 System.out.println(list.stream().anyMatch(s->s>40));
		 System.out.println(list.stream().noneMatch(d->d>0));
		 
		long result=list.stream().count();
		System.out.println(result);
		
		Integer redu=list.stream().reduce(0, (sum,b)->sum+b);
		System.out.println(redu);
		
		}

	}


