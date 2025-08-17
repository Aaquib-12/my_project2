package allsession;

import java.util.Scanner;

public class Calculatorswitch {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter a, b values");
int a = scan.nextInt(), b = scan.nextInt();
System.out.println("Select operator");
char operator = scan.next().charAt(0);
switch(operator)
{
case '+' : System.out.println("Sum =" +(a+b));
break;
case '-' : System.out.println("Sub =" +(a-b));
break;
case '*' : System.out.println("Mul =" +(a*b));
break;
default : System.out.println("Invalid operator");
}
	}

}
