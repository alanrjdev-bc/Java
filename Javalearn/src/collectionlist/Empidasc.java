package collectionlist;

import java.util.Comparator; 

public class Empidasc  implements  Comparator <Employe1> {

	@Override
	public int compare(Employe1 o1, Employe1 o2) {
		if(o1.getId()>o2.getId()) {
			return 3;
		}else if(o1.getId()<o2.getId()) {
			return -1;
		}
		else {
		return 0;  
		}
	}

}
