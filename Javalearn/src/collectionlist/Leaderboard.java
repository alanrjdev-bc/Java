package collectionlist;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Leaderboard  {

	public static void main(String[] args) {
		Map<Integer,String> list=new HashMap();
		list.put(2, "Alan");
		list.put(1, "Rahul");
		list.put(4, "Manu");
	    list.put(6, "Jince");
	    
	    

	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the player name : ");
	    String name=sc.next();
	    System.out.println("Enter the Score : ");
	    int score=sc.nextInt();
	    
	    
	    
	    
	    
	}

}
