package allsession;

import java.util.Scanner;

public class Scanner_example2 {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Name");
String name = scan.nextLine();

System.out.println("Enter age");
int age = scan.nextInt();

System.out.println("Enter Marks");
int marks = scan.nextInt();

System.out.println("Enter Percentage");
int per = scan.nextInt();

System.out.println("Enter Grade");
char grade = scan.next().charAt(0);

System.out.println("Enter Higher Studies");
boolean HS = scan.nextBoolean();

System.out.println("Email ID");
String emailid = scan.next();


System.out.println("NAME :"+ name + "\nAGE : " + age + "\nGRADE :" + grade + "\n MARKS :" + marks + "\nPERCENTAGE :" + per + "\nHIGHER STUDIES :" + HS + "\nEMAILID :"+ emailid);
	}

}
