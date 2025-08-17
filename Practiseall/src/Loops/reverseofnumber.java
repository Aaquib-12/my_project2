package Loops;

import java.util.Scanner;

public class reverseofnumber {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Number");
int num = scan.nextInt();
 int temp = num; 
int rev =0;
while(num>0)
{
int rem = num%10;
 rev = rev*10 + rem;
 num = num/10;
}
System.out.println("reverse of "+ temp + "is " +rev);
if(rev==temp)
	System.out.println("Number is Palindrome");
else
	System.out.println("Not a palindrome");
}
	}


