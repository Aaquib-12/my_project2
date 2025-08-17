package allsession;

import java.util.Scanner;

public class Bestofmarks {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter main marks");
int mainmarks = scan.nextInt();
System.out.println("Did you attempted improvement exam");
String answer = scan.next();
if(answer.equals("yes"))
{
System.out.println("Enter improvement marks");	
int impmarks = scan.nextInt();
if(impmarks>mainmarks)
	System.out.println("Final Marks :" + impmarks);
else
	System.out.println("Final Marks :" + mainmarks);
	
}
else
	System.out.println("Final Marks :" + mainmarks);
	}

}
