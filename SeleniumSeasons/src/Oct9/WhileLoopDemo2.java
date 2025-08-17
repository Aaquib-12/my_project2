package Oct9;

import java.util.Scanner;

public class WhileLoopDemo2 {

	public static void main(String[] args) {

		
     while(true)
     {
    	 System.out.println("Enter a Chararcter");
    	 Scanner scan = new Scanner(System.in);
    	 char ch= scan.next().charAt(0);
    	 
    	 if(ch=='x'|| ch=='X')
    	 {
    		 System.out.println("Incorrect Character Entered...Program Termainated...");
    		 break;
    	}
    	 
    	 else
    		 System.out.println("Character Entered :"+ch);
    	 
    	 
    	 
    	 
     }
	
		
		
		
		
		
		
		
		
	}

}
