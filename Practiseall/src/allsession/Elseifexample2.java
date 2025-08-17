package allsession;

import java.util.Scanner;

public class Elseifexample2 {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter a, b & c values");
int a = scan.nextInt(), b = scan.nextInt(), c = scan.nextInt();
if(a>b && a>c)
	System.out.println("A is greater");
else if (a ==b && a==c)
	System.out.println("Values are equal");
else if (b>a && b>c)
System.out.println("B is greater");
else
	System.out.println("C is greater");
	}

}
