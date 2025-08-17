package Array;

import java.util.Scanner;

public class Array2 {
	public static void main(String[] args) {
	/*	Scanner scan = new Scanner(System.in);
		System.out.println("Enter array size");
		int size = scan.nextInt();
		
		int a[] = new int[size];
		System.out.println("Enter values of array");
		
		for(int i=0;i<a.length;i++)
		{
	a[i]= scan.nextInt();
			
		}
		System.out.println("Array value using for each");
		for(int x : a)
		{
			System.out.println(x);
		}
			
		*/
		
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter array size");
        int size = scan.nextInt();
        
        int a[] = new int[size];
        System.out.println("Enter Array values");
        for(int i=0;i<a.length;i++)
        {
       	a[i]=scan.nextInt();
        }
		System.out.println("Array values using for each");
		for(int x: a)
		{
			System.out.println(x);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		}

}
