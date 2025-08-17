package Array;

import java.util.Scanner;

public class MaxMinArray {
	public static void main(String[] args) {
	/*	Scanner scan = new Scanner(System.in);
         System.out.println("Enter Array size");
         int size = scan.nextInt();
         
         int a[] = new int [size];
         System.out.println("Enter array values");
         for(int i=0;i<a.length;i++)
         {
        	a[i] = scan.nextInt(); 
        	
         }
int max = a[0];
int min = a[0];
for(int i=0;i<a.length;i++)
{
	if(max<a[i])
		max= a[i];
	if(min>a[i])
		min= a[i];
	
}
	System.out.println("Greatest value of array :" + max);
	System.out.println("Smallest value of array :" + min);
	
	
	 */
		
		/*
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter Array size");
	int size = scan.nextInt();
	
	int a[]= new int[size];
	System.out.println("Enter array values");
	for(int i=0;i<a.length;i++)
	{
		a[i]=scan.nextInt();
	}
	
	int max = a[0];
	int min = a[0];
	for(int i=0;i<a.length;i++)
	{
		if(max<a[i])
			max = a[i];
		if(min>a[i])
			min = a[i];
		
	}
	
		
	System.out.println("Greatest value of array :" + max);
	System.out.println("Smallest value of array :" + min);		
	*/
		
		
		
		int size = 4;
		int a[] = {10,2,-1,1,-11};
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		int max= a[0];
		int min = a[0];
		for(int i=0;i<a.length;i++)
		{
			if(max<a[i])
				max = a[i];
			if(min>a[i])
				min = a[i];
			
		}
	System.out.println("Greatest value :" + max);
	System.out.println("Smallest value :" + min);
		
		
}
}