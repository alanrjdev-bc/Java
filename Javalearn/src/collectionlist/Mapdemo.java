package collectionlist;
import java.util.HashMap;
import java.util.Map;

public class Mapdemo {

	public static void main(String[] args) {
		Map<Integer,String> list=new HashMap();
		list.put(1, "Rahul");
		list.put(2, "Alan");
		list.put(3, "Amal");
		list.put(4, "Amal");
		list.put(5, "Kiran");
	
		Map<Integer,String> list1=new HashMap();
		list1.put(1, "Rahul");
		list1.put(2, "Alan");
		list1.put(3, "Amal");
		list1.put(4, "Amal");
		list1.put(5, "Kiran");
		list.put(6, "Josi");
		
		for(Map.Entry map : list1.entrySet()) {
			System.out.println(map.getKey()+ ""+ map.getValue());
			
			
		}
	
//		System.out.println(list);
//		list.remove(2);
//		System.out.println(list);
//		System.out.println(list1);
//		System.out.println(list.isEmpty());
//		System.out.println(list.equals(list1));
//		System.out.println(list.get(3));
//		System.out.println(list.containsValue(5));
//		System.out.println(list.containsKey(4));
//		
//       
		
	

	}

}
