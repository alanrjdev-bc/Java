package collectionlist;

import java.util.LinkedHashMap;
import java.util.Map;

public class Linkedmapdemo {

	public static void main(String[] args) {
		Map<Integer , String> list=new LinkedHashMap();
		list.put(120, "Alameen");
		list.put(110, "Arun");
		list.put(104, "manu");
		list.put(222, "Sonu");
		list.put(null,null);
		list.put(null, null);
		list.put(333, null);
		for(Map.Entry map:list.entrySet()) {
			System.out.println(map.getKey()+ "" + map.getValue());
		}
		

	}

}
