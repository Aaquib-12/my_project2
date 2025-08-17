package allsession;

import java.util.Scanner;

public class Scanner_examples {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Name");
String name=scan.nextLine();
System.out.println("Enter age");
int age = scan.nextInt();
System.out.println("Name :" + name + "\nAGE :" + age );

	}

}
