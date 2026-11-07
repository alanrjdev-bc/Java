package practiceexception;

public class DivisionNotpossibleException extends ArithmeticException {

	@Override
	public String getMessage() {
		return "divide by 0 is not possible";
	}

}
