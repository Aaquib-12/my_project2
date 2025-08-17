package allsession;

import java.util.Scanner;

public class Elseifexample3 {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Character");
char val = scan.next().charAt(0);
if(val>='A' && val<='Z')
	System.out.println("Uppercase Alphabet");
else if(val>='a' && val<='z')
	System.out.println("Lowercase Alphabet");
else if(val>='0' && val<='9')
	System.out.println("Digits");

else
	System.out.println("Special character");

	}

}
