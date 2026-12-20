package collectionlist;

import java.util.Comparator;

public class EmpName implements Comparator <Employe1>{

	@Override
	public int compare(Employe1 o1, Employe1 o2) {
		return o1.getName().compareTo(o2.getName()); 
	}

	

}
