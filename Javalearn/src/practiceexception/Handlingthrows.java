package practiceexception;

public class Handlingthrows {

	public static void main(String[] args) {
		try {
		a();
		}
		catch(InterruptedException eds) {
			System.out.println(eds);
			}
	}
	public static void  a() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("hi");
	}

}
