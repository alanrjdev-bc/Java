package practiceexception;

public class Employe {
	
	public static void Promotemploye(String name ,int yearofexperiance) {
		try {
			if(yearofexperiance<3) {
				throw new NotEleigibleforpromotion();
			}
			else {
				System.out.println("Eligible");
			}
		}
		
		catch(NotEleigibleforpromotion ed) {
			System.out.println(ed.getMessage());
		}
		
	}
	public static void main(String[] args) {
		Promotemploye("Alan",2);
		

	}

}
