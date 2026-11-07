package practiceexception;

public class Format {

	public static void main(String[] args) {
		try {
		int n=Integer.parseInt("1ab");
		System.out.println(n);
		}
		catch(NumberFormatException exc) {
			System.out.println(exc);
			
		}
		System.out.println("Rest of the code Work");
	}

}
