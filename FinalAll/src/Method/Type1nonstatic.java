package Method;

import java.util.Scanner;

public class Type1nonstatic {
public void product()
{
Scanner scan = new Scanner(System.in);
System.out.println("Enter a,b values");
int a=scan.nextInt(), b=scan.nextInt();
System.out.println("Product = " + (a*b));

}
public static void main(String[] args) {
	Type1nonstatic obj = new Type1nonstatic();
	obj.product();
}
}