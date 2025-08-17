package allprograms;

import java.util.Scanner;

public class BestofMarksifelse {

	public static void main(String[] args) {
		/*Scanner scan = new Scanner(System.in);
System.out.println("Enter Main Exam Marks");
int mainmarks = scan.nextInt();
System.out.println("Did you attempted Improvement Exams");
String answer = scan.next();

if(answer.equals("yes"))
{
System.out.println("Enter Improvement Exam Marks");
int impmarks = scan.nextInt();

if(impmarks>mainmarks)
	System.out.println("Final Marks :" + impmarks);
else
	System.out.println("Final Marks :" + mainmarks);
	
	
}

else
	System.out.println("Final Marks :" + mainmarks);

*/

Scanner scan = new Scanner(System.in);
System.out.println("Enter Main Exam Marks");
int mainmarks= scan.nextInt();
System.out.println("Did you attempted improvement exams");
String answer = scan.next();
if(answer.equals("yes"))
{
	System.out.println("Enter improvement exam marks");
	int impmarks = scan.nextInt();
	if(impmarks>mainmarks)
		System.out.println("Final Marks :" + impmarks);
	else
		System.out.println("Final Marks :"+ mainmarks);
}


else
	System.out.println("Final Marks :" + mainmarks);






}
	}


