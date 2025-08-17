package Array;

import java.util.Scanner;

public class Reverseofwords {
public static void main(String[] args) {
	/*Scanner scan = new Scanner(System.in);
	System.out.println("Enter String");
	String name = scan.nextLine();
	String result[]=name.split(" ");
	for(int i=0;i<result.length;i++)
	{
		System.out.println(result[i]);
	}
	String finalresult = "";
	for(int i =result.length-1;i>=0;i--)
	{
		if(i!=0)
		finalresult+=result[i]+ " ";
		else
			finalresult+=result[i];
	}
	System.out.println("Final Result :"+finalresult);
	*/
	 
	 Scanner scan = new Scanner (System.in);
	 System.out.println("Enter String");
	 String name = scan.nextLine();
	 
	 String result[]=name.split(" ");
	 for(int i=0;i<result.length;i++)
	 {
		 System.out.println(result[i]);
	 }
	  String finalresult = "";
	  
	  for(int i=result.length-1;i>=0;i--)
	  {
		  if(i!=0)
			  finalresult+= result[i]+ " ";
		  else
			  finalresult+= result[i];
	  }
	 System.out.println("Final result :" + finalresult);
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
}
