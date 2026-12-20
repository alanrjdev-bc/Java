package collectionlist;

import java.util.Comparator;

public class Productbyprice implements Comparator <Product>  {

	@Override
	public int compare(Product o1, Product o2) {
		if(o1.getprice()>o2.getprice()) {
			return 1;
		}
		else if (o1.getprice()<o2.getprice()) {
			return -1;
		}
		else {
		return 0;
		}
	}

	

}
