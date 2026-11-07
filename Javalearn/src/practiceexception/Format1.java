package practiceexception;

public class Format1 {

	public static void main(String[] args) {
		try {
		String str=null;
		System.out.println(str.length());
		}
		catch(NumberFormatException ed) {
			System.out.println(ed);
			}
		finally {
			System.out.println("Finally block always Executes");
		}
		System.out.println("hi");
	}

}
