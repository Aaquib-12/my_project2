package Methods;

import java.util.Scanner;

public class Student {
private int  Id;
private String name;
private Scanner scan;

private void acceptDetails()
{
	System.out.println("Enter name, Id");
	name = scan.nextLine();
	Id = scan.nextInt();
}
private void Displaydetails()
{
	System.out.println("Name :" + name + "\n ID :" + Id);
}
private int[] acceptmarks()
{
	int marks[] = new int[6];
	System.out.println("Enter marks");
for(int i = 0;i<marks.length;i++)
marks[i] = scan.nextInt();
return marks;
}
private void Displaymarks(int marks[])
{
	System.out.println("Marks list :");
	for(int i = 0; i<marks.length;i++)
		System.out.println(marks[i]);
}
private int calculatetotalmarks(int marks[])
{
	int total = 0;
	for(int i : marks)
	total+=i;
	return total;
}
private float calculatepercentage(int total)
{
	float per = (float)total/6;
	return per;
}
private void DisplayTotalpercentage(int total, float per)
{
	System.out.println("Total :" + total +"\n Percentage :" + per);
}
private void Displaygrade(float per)
{
	if(per>95)
		System.out.println("Grade: A");
	else if(per>=80 && per<95)
		System.out.println("Grade: B");
	else
		System.out.println("Grade: C");
}
private void DisplayResult(int marks[])
{
	String result = "PASS";
	for(int i =0;i<marks.length;i++)
	{
		if(marks[i]<35)
			result = "FAIL";
		break;
	}
	System.out.println("Result :" + result);
}
	
	public void Displayreportcard(int hallticket)
	{
		scan = new Scanner(System.in);
	this.acceptDetails();
	int marks[] = this.acceptmarks();	
	int total =this.calculatetotalmarks(marks);
	float per= this.calculatepercentage(total);
	
	if(hallticket == 1234)
	{
		System.out.println("Student report card");
		this.Displaydetails();
		this.Displaymarks(marks);
		this.DisplayTotalpercentage(total, per);
		this.Displaygrade(per);
		this.DisplayResult(marks);
		
	}
else
	System.out.println("Invalid hallticket Number");

}
}







/*
ID: 123
Name: Aaquib
Marks List : 90 100 100 100 100 90
total marks : 580
percentage: 90
Grade: A
Result: PASS
*/
