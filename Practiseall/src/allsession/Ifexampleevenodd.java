package allsession;

import java.util.Scanner;

public class Ifexampleevenodd {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter number");
int num = scan.nextInt();
if(num%2 == 0)
	System.out.println("Number is even");
else
	System.out.println("Number is odd");
	}

}
