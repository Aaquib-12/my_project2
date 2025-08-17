package Method;

import java.util.Scanner;

public class Report {
	
	private String name;
	private int id;
	private Scanner scan;
	
	private void acceptdetails()
	{
		System.out.println("Enter Name, ID");
		name=scan.nextLine();
		id=scan.nextInt();
	}
	private void displaydetails()
	{
		System.out.println("Name: "+name + "\nID: "+id);
	}
	
	private int[] acceptmarks()
	{
		int marks[]= new int [5];
		System.out.println("Enter Marks");
		for(int i=0;i<marks.length;i++)
			marks[i]=scan.nextInt();
		return marks;
	}

	private void displaymarks(int marks [])
	{
		System.out.println("Marks List:");
		for(int i=0;i<marks.length;i++)
			System.out.println(marks[i]);
	}
	
	private int calculatetotal(int marks[])
	{
		int total=0;
		for(int i: marks)
		total=total+i;
		return total;
	}
	
	private float calculatepercentage(int total)
	{
		float per = (float)total/5;
		return per;
		
	}
	private void displaytotalpercentage(int total, float per)
	{
		System.out.println("Total Marks:"+total +"\nPercentage:"+per);
	}
	private void displaygrade(float per)
	{
		if(per>=95)
			System.out.println("Grade: A");
		else if(per<=80 && per<95)
			System.out.println("Grade: B");
		else
			System.out.println("Grade: C");
	}
	
	private void displayresult(int marks[])
	{
		String result = "PASS";
		for(int i=0;i<marks.length;i++)
		{
			if(marks[i]<35)
			{
			result = "FAIL";
			break;
			}
		}
		System.out.println("Result:"+result);
		}
	
	public void reportcard(int hallticket)
	{
		scan = new Scanner(System.in);
		if(hallticket==1234)
		{
			this.acceptdetails();
		    int marks[]=this.acceptmarks();
		    int total=this.calculatetotal(marks);
		    float per=this.calculatepercentage(total);
		   
		    System.out.println("Student Report Card");
		    this.displaydetails();
		    this.displaymarks(marks);
		    this.displaytotalpercentage(total, per);
		    this.displaygrade(per);
		    this.displayresult(marks);
		}
		else
		System.out.println("Invalid Hallticket Number");
	}
	
}
