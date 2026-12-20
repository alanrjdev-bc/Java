package collectionlist;
import java.util.Optional;
public class Optionalmethodpractice {

	public static void main(String[] args) {
		Optional<String> name = Optional.ofNullable("Alan");

	     //isPresent
		 System.out.println(name.isPresent());

		 //ifPresent
		 name.ifPresent(n -> System.out.println(n));

		 //orElse()
		  System.out.println(name.orElse("Unknown"));

		 //orElseThrow()
		 
		    }
		

}
