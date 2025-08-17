package Methods;

import java.util.Scanner;

public class Type3scanner {
	public void product(int a, int b)
	{
	System.out.println("Type 3 product =" + (a*b));	
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a,b values");
		int a = scan.nextInt(), b = scan.nextInt();
	
		Type3 obj3 = new Type3();
		obj3.product('A',1);
		obj3.product(a,b);
		obj3.product('a',1);
		
}
}
