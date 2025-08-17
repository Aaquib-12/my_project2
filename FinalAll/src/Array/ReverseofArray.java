package Array;

import java.util.Scanner;

public class ReverseofArray {
	public static void main(String[] args) {
	/*	Scanner scan = new Scanner(System.in);
		System.out.println("Enter Array Size");
		int size = scan.nextInt();
		
		int a[]= new int[size];
		System.out.println("Enter Array Values");
		for(int i=0;i<a.length;i++)
		{
			a[i] = scan.nextInt();
			
		}
		System.out.println("Array values before reverse");
		for(int x:a)
		{
			System.out.println(x +" ");
		}
		
		int j=a.length-1;
		for(int i=0;i<a.length/2;i++,j--)
		{
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
					
		}
		System.out.println("Array values after reverse");
		for(int x:a)
		{
			System.out.println(x+" ");
		}	
		
		*/
		
		/*Scanner scan = new Scanner(System.in);
		System.out.println("Enter Size of Array");
		int size  = scan.nextInt();
		
		int a[]= new int [size];
		System.out.println("Enter Array Values");
		for(int i=0;i<a.length;i++)
		{
			
			a[i] = scan.nextInt();
		}
		System.out.println("Array values before reverse");
		for(int x: a)
		{
			System.out.println(x+ " ");
			
		}
		int j=a.length-1;
		for(int i=0;i<a.length/2;i++,j--)
		{
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
		}
		System.out.println("Array values after reverse");
		for(int x: a)
		{
			System.out.println(x+ " ");
			
		}
		*/
	/*
		int size = 5;
		int a[] = {10,20,30,40,50,60};
		System.out.println("Array values before reverse");
		for(int x: a)
		{
			System.out.println(x+ " ");
		}
		int j = a.length-1;
		for(int i=0;i<a.length/2;i++,j--)
		{
			int temp = a[i];
			a[i]= a[j];
			a[j]= temp;
		}
		System.out.println("Array values after reverse");
		for(int x:a)
{
	   System.out.println(x+" ");
	   
}
*/
		
		
		
		int size = 4;
		int a[] = {50,40,30,20,10};
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		System.out.println("Array values before reverse");
		for(int x: a)
		{
			System.out.println(x+" ");
		}
		int j=a.length-1;
		for(int i=0;i<a.length/2;i++,j--)
		{
			int temp= a[i];
			a[i] = a[j];
			a[j]= temp;
			
		}
		System.out.println("Array values after reverse");
		for(int x: a)
		{
			System.out.println(x+ " ");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
