package Constructor;

public class Employee {
	String name="Aaquib", profile="developer";
	int id=123, salary=60000;
	
	public void search(int id)
	{
		if(this.id==id)
			System.out.println("Name:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("No Data Found");
	}
	public void search(String name)
	{
		if(this.name.equals(name))
			System.out.println("Name:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("No Data Found");
	}
	public void search(int id, String name)
	{
		if(this.name.equals(name) && this.id==id)
			System.out.println("Name:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("No Data Found");
	}
	public void search( String name, int id)
	{
		if(this.name.equals(name) && this.id==id)
			System.out.println("Name:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("No Data Found");
	}

}
