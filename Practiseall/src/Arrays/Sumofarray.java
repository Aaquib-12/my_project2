package Arrays;

import java.util.Scanner;

public class Sumofarray {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter size of array");
int size = scan.nextInt();
int a[]= new int[size];

		System.out.println("Enter array values");
for(int i =0;i<a.length;i++)
{
	 a[i]= scan.nextInt();
}
int sum = 0;
for(int i =0;i<a.length;i++)
{
	sum = sum + a[i];
	
}
System.out.println("Sum of array values :" + sum);
	}

}
