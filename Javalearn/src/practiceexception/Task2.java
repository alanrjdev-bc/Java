package practiceexception;

public class Task2 {

	public static void main(String[] args) {
		try {
			String str=null;
			System.out.println(str.length());
		}
		catch(NullPointerException de) {
			System.out.println(de);
		}
		finally {
			System.out.println("Worked");
		}
	}

}
