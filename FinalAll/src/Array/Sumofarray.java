package Array;

import java.util.Scanner;

public class Sumofarray {
public static void main(String[] args) {
	/*Scanner scan =  new Scanner(System.in);
	System.out.println("Enter size of Array");
	int size = scan.nextInt();
	
	int a[] = new int [size];
	
	System.out.println("Enter array values");
	for(int i=0;i<a.length;i++)
	{
		 a[i] = scan.nextInt();
		
	}
	int sum=0;
	for(int i=0;i<a.length;i++)
	{
		sum = sum+a[i];
		
	}
	System.out.println("Sum of Array values :"  +sum);
	*/
	
	
	/*
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter Array size");
	int size = scan.nextInt();
	
	int a[] = new int[size];
	System.out.println("Enter Array Values");
	for(int i=0;i<a.length;i++)
	{
	a[i]= scan.nextInt();
	}
	
	int sum=0;
	for(int i=0;i<a.length;i++)
	{
		sum = sum + a[i];
	}
	System.out.println("Sum of array values is " +sum);
	
	*/
	
	int size =5;
	int a[]= {10,20,30,40,50,60};
	
	for(int i=0;i<a.length;i++)
	{
		System.out.println(a[i]);
	}
	
	int sum=0;
	for(int i=0;i<a.length;i++)
	{
		sum = sum + a[i];
	}
	
	System.out.println("Sum of arrays is " + sum);
	
	
	
	
	
	
	
	
	
	
	
	
}
}
