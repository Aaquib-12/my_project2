package Methods;

import java.util.Scanner;

public class Type1NS {
	// Type 1 - - without return type without parameters

		public  void product()
		{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a,b values");
		int a = scan.nextInt(), b = scan.nextInt();
		System.out.println("Type1 Product = " + (a*b));
		
		
		}
		public static void main(String[] args) {
			Type1NS obj = new Type1NS();;
			obj.product();
		}
}
