package practiceexception;

public class Division {

	public static void main(String[] args) {
		int a=5;
		int b=0;
		try {
		int c=a/b;
		System.out.println(c);
		}
		catch(ArithmeticException ex) { 
			System.out.println(ex);
			
		}
		System.out.println("continue");
	}

}
