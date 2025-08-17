package allprograms;

import java.util.Scanner;

public class Ifelse {

	

	public static void main(String[] args) {
/*Scanner scan = new Scanner(System.in);
System.out.println("Enter a,b values");
int a = scan.nextInt(), b = scan.nextInt();

if(a>b)
{
System.out.println("A is greater");
}

else
{
	
	System.out.println("B is greater");
}
System.out.println("Hello");

	}
*/
// Greatest of three number
		
		/*	
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a,b,c values");
		int a = scan.nextInt(), b = scan.nextInt(), c = scan.nextInt();
		
		if(a>b && a>c)
			
		{
		System.out.println("A is Greater");
		
		}
		else if(b>c)
			
		{
			System.out.println("B is Greater");
			
		}
		
		else
		{
			System.out.println("C is Greater");
		}
		
		*/

	// check +ve -ve number
		
		/*
	Scanner scan = new Scanner(System.in);
	System.err.println("Enter number");
	int num = scan.nextInt();
	
	if(num>0)
	{
	System.out.println("Number is Positive");	
		
	}
	else if(num<0)
	{
	
	System.out.println("Number is Negative");
	}
	
	else
	{
	System.out.println("Number is Zero");
	}
	
	*/
// check character
		
		/*
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter character");
     char ch = scan.next().charAt(0);
     
     if(ch>='A' && ch<='Z')
    	 
     {
    	
    	 System.out.println("It is a Uppercase Alphabet");
      }
     
      else if (ch>='a' && ch<='z')
		
      {
		System.out.println("It is a Lowercase Alphabet");
      }
     
      else if(ch>='0' && ch<='9')
    	  
      {
     
    	System.out.println("It is a Number");  
      }
     
      else
      {
    	System.out.println("It is a special character");  
      }
  
     */
     // calculator
		
		/*
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a,b values");
		int a= scan.nextInt(), b = scan.nextInt();
		System.out.println("Select Operator");
		char operator = scan.next().charAt(0);
		
		
		if(operator == '+')
		{
			
		System.out.println("sum  :" + (a+b));	
		}
		else if(operator == '-')
		{
		System.out.println("sub :" + (a-b));
		}
		else if(operator == '*')
		{
			
		System.out.println("Mul :" +  (a*b));	
			
		}
		
		else
		{
		System.out.println("Invalid Operator");
		}
	*/	
		
		// Even odd
		/*
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scan.nextInt();
		if(num%2 == 0)   //num%2 -- calculate the remainder when number is divided by 2
		{
		System.out.println("Even Number");
		
		}		
		else
		{
		System.out.println("Odd Number");
			
		}
		
		*/
		
		/*
		int month = 4;
				
		if(month==1)	
		{
			
		System.out.println("January");
		}
		 else if(month==2)	
		 {
			System.out.println("February"); 
		 }
		 else if(month ==3)
		 {
			 System.out.println("March");
		 }
		 else if(month ==4)
		 {
			 System.out.println("April");
		 }
		*/
		
		/*
		int age = 19;
		if(age<18)
		{
		System.out.println("You are a Minor");
		
		}
		else if(age>=18 && age<=24)
		{
		System.out.println("You are a Student");
		
		}
		else
		{
		System.out.println("You are not a student");
		}
		
		*/
		/*
		int month = 13;
				
		if(month>=1 && month<=2 || month == 11 || month == 12 )
		{
		System.out.println("Winter Season");
		}
		else if(month>=3 && month<=6 )
		{	
		System.out.println("Summer Season");	
		}
		else if(month>=7 && month<=9 )
		{
			
			System.out.println("Rainy season");
		}
		else if(month==10)
		{
		System.out.println("Spring Season");
		
		
		}
		
		else
		{
			System.out.println("Invalid Month");
			
		}
		*/
}}
