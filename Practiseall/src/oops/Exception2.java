package oops;

import java.util.Scanner;

public class Exception2 {
public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter age");
	int age = scan.nextInt();
	if(age>=18 && age<=80)

		System.out.println("You can drive the CAR");
	else
	{
		System.out.println(" Sorry You can't drive");
		throw new ArithmeticException("Sorry you can't drive");// this will show the error message in our language(throwing your exception on your condition)
		
	}
	
	}
}

