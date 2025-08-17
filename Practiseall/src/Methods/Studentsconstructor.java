package Methods;

public class Studentsconstructor {

private int id;
private String name;
private float per;


protected Studentsconstructor(int id, String name, float per)
{
System.out.println("I am in Constructor with parameter");	

this.id=id;
this.name=name;
this.per=per;
	
	
	
}	
public Studentsconstructor(String name, float per, int id)
{
System.out.println("I am in Constructor with parameter");	

this.id=id;
this.name=name;
this.per=per;
}

public Studentsconstructor()
{
System.out.println("I am in constructor without parameter");	
id = 125;
name = "golu";
per =100;
}


public void display()
{
System.out.println("Name :" + name + "\n Percentage :" + per + "\n ID :"  + id);	
}
public static void main(String[] args) {
	Studentsconstructor s1 = new Studentsconstructor(123, "Aaquib", 99.9f);
	s1.display();
	Studentsconstructor s2 = new Studentsconstructor("Ahmed", 99.9f, 124);
	s2.display();
	Studentsconstructor s3 = new Studentsconstructor();
	s3.display();
}
}