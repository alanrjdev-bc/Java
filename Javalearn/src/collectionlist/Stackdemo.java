package collectionlist;


import java.util.ListIterator;
import java.util.Stack;


public class Stackdemo {

	public static void main(String[] args) {
		Stack<Integer> list=new Stack();
		list.push(202);
		list.push(123);
		list.push(546);
		list.push(234);
		
		System.out.println(list.peek());
		list.pop();
		System.out.println(list);

		
		ListIterator<Integer> it=list.listIterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	
		
	}

}
