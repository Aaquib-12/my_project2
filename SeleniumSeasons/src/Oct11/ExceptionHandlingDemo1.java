package Oct11;

import java.util.Scanner;

public class ExceptionHandlingDemo1 {

	public static void main(String[] args) {

		
		
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter x value");
		int x = scan.nextInt();
		
		System.out.println("Enter y value");
		int y= scan.nextInt();
		
		try
		{
		
		System.out.println("Quotient is "+x/y);
		
		System.out.println("Remainder is "+x%y);
		
		}
		
		catch(ArithmeticException | NullPointerException e)
		{
			
			System.out.println(e.getMessage());
			System.out.println("Please Enter Non-zero value");
			
		}
		catch(RuntimeException re)
		{
			
		}
		
		finally
		{
			
			System.out.println("In finally block");
		}
		
		System.out.println("End of Program");
		
		
	}

}
