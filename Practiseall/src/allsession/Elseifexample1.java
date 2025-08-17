package allsession;

import java.util.Scanner;

public class Elseifexample1 {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Number");
int Num = scan.nextInt() ;
if(Num>0)
	System.out.println("Number is positive");
else if(Num<0)
	System.out.println("Number is negative");
else
	System.out.println("Number is zero");



	}

}
