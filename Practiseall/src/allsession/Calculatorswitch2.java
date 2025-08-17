package allsession;

import java.util.Scanner;

public class Calculatorswitch2 {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter a, b Values");
int a = scan.nextInt(), b = scan.nextInt();
System.out.println("Select Operator");
char operator = scan.next().charAt(0);
switch(operator)
{
case '+' : System.out.println("sum = :" + (a+b));
break;
case '-': System.out.println("sub = :" + (a-b));
break;
case '*': System.out.println("Mul = :" + (a*b));
break;
default : System.out.println("Invalid operator");
}

}
}
	
	


