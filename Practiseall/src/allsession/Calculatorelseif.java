package allsession;

import java.util.Scanner;

public class Calculatorelseif {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Select operator");
char operator = scan.next().charAt(0);
System.out.println("Enter value of a & b");
int a = scan.nextInt(), b = scan.nextInt();

if(operator == '+')
	System.out.println(a + b);
else if(operator == '-')
	System.out.println(a - b);
else if(operator == '*')
	System.out.println(a * b);
else
	System.out.println("Invalid operator");
	}

}
