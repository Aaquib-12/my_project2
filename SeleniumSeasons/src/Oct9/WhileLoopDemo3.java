package Oct9;

import java.util.Scanner;

public class WhileLoopDemo3 {

	public static void main(String[] args) {

		
		while(true)
			
		{
			
			System.out.println("Enter Value");
			Scanner scan = new Scanner(System.in);
			int ch = scan.nextInt();
			
			if(ch!=0 && ch!=100)
			{
			System.out.println("You have Entered :"+ch);	
				
			}
			else
				{
				
				System.out.println("Incorrect Character Entered...Program Termainated...");
			    break;
				
				}
			
			}
		
		
	}

}
