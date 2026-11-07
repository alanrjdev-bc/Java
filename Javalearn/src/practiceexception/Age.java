package practiceexception;

public class Age {

	public static void main(String[] args) {
        Underage(12);
	}

	public static void Underage(int age) {
		try {
		if(age <18) {
			throw new UnderAgeException();
		}
		else {
			System.out.println("Eligible to vote ");
		}
	}
		catch(UnderAgeException es) {
			System.out.println(es.getMessage());
		}
		finally {
			System.out.println("Finally works");
		}
	}
}
