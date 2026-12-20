package Enumerationpractice;

public class Taskseason {

	public static void main(String[] args) {
		
		System.out.println(Season.MANSOON);
        Season []values=Season.values();
        System.out.println(values);
		for(Season data:Season.values()) {
			System.out.println(data);
		}
		Season valueof= Season.valueOf("SUMMER");
		System.out.println(valueof);
		
		
		switch(valueof) {
		
		case  SUMMER:{
			System.out.println("SUMMER");
		}
		
		case WINTER:{
			System.out.println("WINTER");
		}
		case MANSOON:{
			System.out.println("MANSOON");
		}
		}
		

	}

}
