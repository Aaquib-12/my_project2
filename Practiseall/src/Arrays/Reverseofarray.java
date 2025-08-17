package Arrays;

import java.util.Scanner;

public class Reverseofarray {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter array size");
		int size = scan.nextInt();
		int a[] = new int[size];
		System.out.println("Enter array values");
		for(int i=0;i<a.length;i++)
		{
		 a[i]= scan.nextInt();
		 
		}
		System.out.println("Array values before reverse");
		for(int x : a)
		{
			System.out.print(x + " ");
		}
		//logic
		int j = a.length-1; //last index
		for(int i =0;i<a.length/2;i++,j--)
		{
			int temp = a[i];
			 a[i] = a[j];
			a[j] = temp ; 
					
		}
		System.out.println("\nArray values after reverse");
		for(int x : a)
		{
			System.out.print(x + " ");
	}

}}
