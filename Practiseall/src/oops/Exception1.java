package oops;

import java.util.Scanner;

public class Exception1 {
	public static void main(String[] args) {
		System.out.println("I am Main Method");
		
		int a = 10;
		Scanner scan = null;
		int marks[] = {10,20};
		try {
         System.out.println("Enter a value");
         System.out.println(marks[8]);
         a = scan.nextInt();
		int b = a/0;
		System.out.println("B :" + b);
		}
		catch(ArithmeticException e) 
		{
		System.out.println("A number cannot divide with zero");
		}
		catch(NullPointerException e) 
		{
		System.out.println(e.getMessage());
		}
		catch(Exception e) 
		{
			//e.printStackTrace();
		System.out.println(e.getMessage());
		}
		finally
		{
		System.out.println("I am here");	
		}
		
		
		System.out.println("Program terminated");
	}
}
