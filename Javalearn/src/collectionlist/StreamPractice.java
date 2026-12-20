package collectionlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice {

	public static void main(String[] args) {
		List <Integer> list=new ArrayList();
        list.add(122);
        list.add(334);
        list.add(333);
        list.add(333);
        list.add(456);
        List<Integer>li=list.stream().sorted().map(k->k/2).collect(Collectors.toList());
        List<Integer>ld=list.stream().sorted(Collections.reverseOrder()).map(h->h).collect(Collectors.toList());
        List<Integer>le=list.stream().filter(y->y%2==0).collect(Collectors.toList());
        List<Integer>lt=list.stream().distinct().limit(4).collect(Collectors.toList());
        List<Integer>lg=list.stream().skip(2).collect(Collectors.toList());
        System.out.println(li);   
        System.out.println(ld);
        System.out.println(le);
        System.out.println(lt);
        System.out.println(lg);
        		
	}

}
