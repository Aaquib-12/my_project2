package Arrays;

import java.util.Scanner;

public class Maxmin {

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
		// Max Min
		int max = a[0];
		int min = a[0];
		for(int i = 0;i<a.length;i++)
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
