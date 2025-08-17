package allprograms;

import java.util.Scanner;

public class Seriesofpalindrome {
	public static void main(String[] args) {
	/*	Scanner scan = new Scanner(System.in);
		System.out.println("Enter Range");
		int lw = scan.nextInt(), up = scan.nextInt();
		for(int i=lw; i<=up; i++)
		{
			int rev = 0;
			int num = i;
			int temp = num;
			while(num>0)
			{
				int rem = num%10;
				rev = rev*10 + rem;
				num= num/10;
				
			}
			if(temp==rev)
				System.out.println(i);
		}
*/
		
	int lw = 10, up= 100;
	for(int i =10;i<=100;i++)
	{
		int rev = 0, rem;
		int num = i;
		int temp = num;
		while(num>0)
		{
			rem = num%10;
			rev = rev*10+rem;
			num = num/10;
		}
		if(temp==rev)
			System.out.println(i);
	}
		
		
		
		
		
		
		
		
		
		

}
}