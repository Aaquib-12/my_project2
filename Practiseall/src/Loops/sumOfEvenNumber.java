package Loops;

import java.util.Scanner;

public class sumOfEvenNumber {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Range");
int sum = 0;
int lw = scan.nextInt(), up = scan.nextInt();

for(int i=lw;i<=up;i++)
{
	if(i%2 ==0)
	{
	System.out.println(i);
	sum = sum + i;
	}
}
	System.out.println("Sum :" + sum);
	}
	}


