package allprograms;

import java.util.Scanner;

public class Gameifelse {
public static void main(String[] args) {
/*Scanner scan = new Scanner(System.in);
System.out.println("Enter level 1 score");
int lev1 = scan.nextInt();
if(lev1>=3000)
{
	System.out.println("Congrats\nEnter Level 2 Score");
	int lev2 = scan.nextInt();
	if(lev2>=6000)
	{
		System.out.println("Congrats\nEnter Level 3 Score");
		int lev3 = scan.nextInt();
		if(lev3>=9000)
			System.out.println("Congrats You have won the Game");
		
		else
		{
		System.out.println("You are runner up");		
		}
	}
	else
	{
		System.out.println("Nice attempt try next time");
		
	}
}
else
{
System.out.println("Very bad play");	
}
*/
	
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter level 1 score");
	int lev1 = scan.nextInt();
	if(lev1>=3000)
	{
		System.out.println("Congrats\n Enter level 2 score");
	int lev2 = scan.nextInt();
	if(lev2>=6000)
	{
		System.out.println("Congrats\n Enter level 3 score");
		int lev3 = scan.nextInt();
		if(lev3>=9000)
		{
		System.out.println("Congrats u have won the game");
		}
		else
			System.out.println("U are runner up");
		}
		
		else
			System.out.println("Nice played try next time");
	}
	else
		System.out.println("Bad play try next time");
	
	
	
	
}
}