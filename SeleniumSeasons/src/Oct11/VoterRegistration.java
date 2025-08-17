package Oct11;

import java.util.Scanner;

public class VoterRegistration {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.println("...Welcome to voter Registration...");
		System.out.println("Enter Your Age :");
		
		int age= scan.nextInt();
		
		if(age>=18)
		{
			System.out.println("You are Eligible for Voting");
		}
		else
		{
			try
			{
			throw new InvalidAgeException();
			
			
			}
			
			catch(InvalidAgeException e)
			{
				System.out.println(e.getMessage());
				
			}
		}
		
		System.out.println("End of Program");
		
		
	}

}
