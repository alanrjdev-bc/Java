package practiceexception;

public class Propagation {

	public static void main(String[] args) {
		try {
			a();
		}
		catch(ArithmeticException ed) {
			System.out.println(ed);
		}
		
	 }

	public static void a() {
		int a = 2 / 0;
	}

}
