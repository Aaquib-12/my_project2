package Method;

import java.util.Scanner;

public class Student1 {
	private int id;
	private String name;
	private Scanner scan;
	
	private void acceptdetails()
	{
		System.out.println("Enter Name, ID");
		name=scan.nextLine();
		id=scan.nextInt();
	}
	private void displaydetails()
	{
		System.out.println("Name:"+name+"\nID:"+id);
	}
	private int[] acceptmarks()
	{
		int marks[]= new int[5];
		System.out.println("Enter Marks");
		for(int i=0;i<marks.length;i++)
			marks[i]=scan.nextInt();
		return marks;
	}
	private void displaymarks(int marks[])
	{
		System.out.println("Marks List:");
		for(int i=0;i<marks.length;i++)
			System.out.println(marks[i]);
	}
private int calculatetotalmarks(int marks[])
{
	int total=0;
	for(int x: marks)
		total+=x;
	return total;
	
}
	private float calculatepercentage(int total)
	{
		float per= (float)total/6;
		return per;
	}
	private void displaytotalpercentage(int total, float per)
	{
		System.out.println("Total:"+total +"\nPercentage:"+per);
	}
	private void displaygrade(float per)
	{
		if(per>=95)
			System.out.println("Grade:A");
		else if(per>=80 && per<95)
			System.out.println("Grade:B");
		else
			System.out.println("Grade:C");
	}
	private void displayresult(int marks[])
	{
		String result ="PASS";
		for(int i=0;i<marks.length;i++)
		{
		if(marks[i]<35)
		{
			result="FAIL";
		break;
		}
		}
		System.out.println("Result:"+result);
	}
	public void displayreportcard(int hallticket)
	{
		if(hallticket==12345)
		{
			scan=new Scanner(System.in);
			this.acceptdetails();
			int marks[]=this.acceptmarks();
			int total=this.calculatetotalmarks(marks);
			float per=this.calculatepercentage(total);
			
			System.out.println("Report Card of Aaquib");
			this.displaydetails();
			this.displaymarks(marks);
			this.displaytotalpercentage(total, per);
			this.displayresult(marks);
			this.displaygrade(per);
			
		}
		else
			System.out.println("Invalid Hallticket Number");
}
	
}
