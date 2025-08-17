package Method;

public class Staticpolymorphism {
	String name = "Aaquib", profile="Tester";
	int id =1234; long salary =45000;
	
	public void search(int id)
	{
		if(this.id==id)
			System.out.println("ID:"+id+"\nName:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("Data not Found");
		}
	
	public void search(String name)
	{
		if(this.name.equals(name))
			System.out.println("ID:"+id+"\nName:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("Data not Found");
		
	}
	public void search(int id, String name)
	{
		if(this.id==id && this.name.equals(name))
			System.out.println("ID:"+id+"\nName:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("Data not Found");
		
	}
	public void search(String name, int id)
	{
		if(this.id==id && this.name.equals(name))
			System.out.println("ID:"+id+"\nName:"+name+"\nProfile:"+profile+"\nSalary:"+salary);
		else
			System.out.println("Data not Found");
		
	}
}
