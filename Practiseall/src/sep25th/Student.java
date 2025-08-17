package sep25th;

public class Student {
	
	int rollno;
	String name;
	
	public void setDetails(int rollno, String name)
	{
		this.rollno=rollno;
		this.name=name;
	}
	
	public void getDetails()
	{
		System.out.println("Roll No:"+rollno +"\nStudent Name:"+name);
	}

}
