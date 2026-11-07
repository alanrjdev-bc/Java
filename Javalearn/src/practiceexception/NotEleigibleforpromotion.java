package practiceexception;

public class NotEleigibleforpromotion extends  ClassNotFoundException{
	
	@Override
	 public String getMessage() {
		return "Not eligible for Promotion";
		 
	 }

	

}
