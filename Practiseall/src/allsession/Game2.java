package allsession;

import java.util.Scanner;

public class Game2 {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter level 1 score");
int score = scan.nextInt();
if(score>=3000)
{
	System.out.println("Congrats you have reached level 2\nEnter level 2 score");
	score=scan.nextInt();
	if(score>=6000)
	{
		System.out.println("Congrats you have reached level 2\nEnter level 3 score");
		score=scan.nextInt();
		if(score>=9000)
			System.out.println("You won the Game");
		else
			System.out.println("You are runner up");
	}
	else
		System.out.println("Nice attempt try next time");
}
	else
	{
		System.out.println("Very bad play try next time");
	}
	}}


