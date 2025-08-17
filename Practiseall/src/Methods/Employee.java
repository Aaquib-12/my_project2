package Methods;

public class Employee {
int id = 124, salary = 50000;
String name = "Aaquib", profile = "Tester";

public void search(int id)
{
if(this.id==id)
	System.out.println("ID :" +id + "\n Name :" + name + "\n Profile :" + profile + "\n Salary :" + salary);
	else
		System.out.println("Data not found");

}
public void search(String name)
{
if(this.name==name)
	System.out.println("ID :" +id + "\n Name :" + name + "\n Profile :" + profile + "\n Salary :" + salary);
	else
		System.out.println("Data not found");
}
public void search(int id,String name)
{
if(this.name==name&& this.id==id)
	System.out.println("ID :" +id + "\n Name :" + name + "\n Profile :" + profile + "\n Salary :" + salary);
	else
		System.out.println("Data not found");
}
public void search(String name,int id)
{
if(this.name==name&& this.id==id)
	
	System.out.println("ID :" +id + "\n Name :" + name + "\n Profile :" + profile + "\n Salary :" + salary);
	else
		System.out.println("Data not found");
}

}