package collectionlist;

import java.util.Map;
import java.util.TreeMap;

public class Treemapdemo {

	public static void main(String[] args) {
	   Map<Integer,String> list=new TreeMap();
	   list.put(110, "Rahul");
	   list.put(102, "Alan");
	   list.put(123,"Sharath");
	   list.put(144, null);
	   list.put(355, null);
	   list.put(133, "Nihal");
	   
	   for(Map.Entry map:list.entrySet()) {
		   System.out.println(map.getKey()+" "+map.getValue());
	   }
	}

}
