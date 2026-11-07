package practiceexception;

public class Task3 {

	public static void main(String[] args) {
		int arr[]=new int[3];
		try {
			arr[5]=10/1;
		}
		catch(ArithmeticException eds) {
			System.out.println(eds);
		}
		catch(ArrayIndexOutOfBoundsException ed) {
			System.out.println(ed);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("Rest code will Work");
		

	}

}
