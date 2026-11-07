package practiceexception;

public class MaxAttemptsExceededException extends ClassNotFoundException{
	

	@Override
	public String getMessage() {
		return "Maximum Attempt reached"; 
		
	}

}
