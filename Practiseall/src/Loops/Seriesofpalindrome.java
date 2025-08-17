package Loops;

import java.util.Scanner;

public class Seriesofpalindrome {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Range");
		int sum = 0;
		int lw = scan.nextInt(), up = scan.nextInt();

		for(int i=lw;i<=up;i++)
		{ int num = i;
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

}}
