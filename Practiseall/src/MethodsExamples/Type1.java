package MethodsExamples;

import java.util.Scanner;

public class Type1 {
	
	// without returntype without parameters
	
	
	public static void product()
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a,b values");
		int a=scan.nextInt(), b=scan.nextInt();
		System.out.println("Type1 Product: "+(a*b));
		
	}
	
	public static void main(String[] args) {
		
		//product();
		//Type1.product();
	}

}
