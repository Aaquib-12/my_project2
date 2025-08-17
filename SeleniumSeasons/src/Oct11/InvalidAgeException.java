package Oct11;

public class InvalidAgeException extends RuntimeException {
	
	
	public InvalidAgeException()
	{
	   super("You are not Eligible for voting...try once you reach age 18 ");	
		
	}

}
