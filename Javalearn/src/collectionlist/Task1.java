package collectionlist;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Task1 {

	public static void main(String[] args) {
		List <Integer> list=new ArrayList();
        list.add(10);
        list.add(300);
        list.add(450);
        list.add(600);
        list.add(9);
        List<Integer> a=list.stream().filter(y->y>50).limit(3).collect(Collectors.toList());
        System.out.println(a);

	}

}
