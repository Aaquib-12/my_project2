package allsession;

import java.util.Scanner;

public class Gameexample {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter level-1 score");
int score = scan.nextInt();
if(score>=3000)
{	
System.out.println("Congratulations you have unlocked level -2");
System.out.println("Enter level-2 score");
 score = scan.nextInt();
if(score>=6000)
{
	System.out.println("Congratulations you have unlocked level -3");

System.out.println("Enter level-3 score");
 score = scan.nextInt();
if(score>=9000)
	System.out.println("You won the game");
else
	System.out.println("You are runner up");
}

else

System.out.println("Nice attempt try next time");
}

else	
System.out.println(" very bad play Try next time");
}
	
}

	


