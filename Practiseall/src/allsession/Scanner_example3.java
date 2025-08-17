package allsession;

import java.util.Scanner;

public class Scanner_example3 {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Name");
String name = scan.nextLine();

System.out.println("Enter Age");
int age = scan.nextInt();

System.out.println("Email ID");
String emailid = scan.next();

System.out.println("Enter Marks");
int marks = scan.nextInt();

System.out.println("Enter Percentage");
int per = scan.nextInt();

System.out.println("Enter Grade");
char grade = scan.next().charAt(0);

System.out.println("Enter Higher Studies");
boolean HS = scan.nextBoolean();
System.out.println("NAME :" + name + "\nAGE :" + age + "\nEMAILID :" + emailid + "\nMARKS : " + marks + "\nPERCENTAGE :" + per + "\nGRADE :" + grade + "\nHIGHERSTUDIES :" + HS);
	}

}
