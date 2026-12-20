package collectionlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Productobj {

	public static void main(String[] args) {
		Product obj=new Product("Phone",2,45000.5);
		Product obj1=new Product("pendrive",3,5000.3);
		Product obj2=new Product("Speaker",1,13500.1);
		Product obj3=new Product("Ac",4,445500.34);
		
		List<Product> list=new ArrayList();
		list.add(obj);
		list.add(obj1);
		list.add(obj2);
		list.add(obj3);
		
		System.out.println(list);
		Collections.sort(list,new Productquantity());
		System.out.println(list);
		

	}

}
