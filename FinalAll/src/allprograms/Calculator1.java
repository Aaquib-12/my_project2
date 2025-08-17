package allprograms;

import java.util.Scanner;

public class Calculator1 {
public static void main(String[] args) {
	/*Scanner scan = new Scanner(System.in);
	System.out.println("Enter a,b values");
	int a = scan.nextInt(), b=scan.nextInt();
	System.out.println("Enter Operator");
	char operator = scan.next().charAt(0);
	switch(operator)
	{
	case '+' : System.out.println("sum :" + (a+b));
	break;
	case '-' : System.out.println("sub :" + (a-b));
	break;
	case '*' : System.out.println("Mul :" + (a*b));
	break;
	default : System.out.println("Invalid operator");
	*/
	
	/*
	Scanner scan =  new Scanner(System.in);
	System.out.println("Enter values of a,b");
	int a = scan.nextInt(), b=scan.nextInt();
	System.out.println("Enter operator");
	char operator  = scan.next().charAt(0);
	switch(operator)
	{
	
	case '+': System.out.println("Sum :" + (a+b));
	break;
	case '-': System.out.println("Sub :" + (a-b));
	break;
	case '*': System.out.println("Mul :" + (a*b));
	break;
	default : System.out.println("Invalid Operator");
	*/
	
	
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter a,b values");
	int a= scan.nextInt(), b= scan.nextInt();
	System.out.println("Select operator");
	char operator = scan.next().charAt(0);
	
	switch(operator)
	{
	case'+' : System.out.println("Sum :" + (a+b));
	break;
	case'-' : System.out.println("Sub :" + (a-b));
	break;
	case'*' : System.out.println("Mul:" + (a*b));
	break;
	case'/' : System.out.println("Div:" + (a/b));
	break;
	default : System.out.println("Invalid operator");
	}
	

}
	}

