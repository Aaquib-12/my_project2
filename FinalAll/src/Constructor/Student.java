package Constructor;

public class Student {
	private String name;
	private int id;
	private float per;
	
	public Student(int id, String name, float per)
	{
		System.out.println("I am in constructor with parameter");
		this.name=name;
		this.id=id;
		this.per=per;
	}

	 public Student(float per, String name, int id)
	{
		System.out.println("I am in constructor with parameter");
		this.name=name;
		this.id=id;
		this.per=per;
	}

	public Student()
	{
		System.out.println("I am in constructor without parameter");
		name="Ahmed";
		id=142;
		per=99.9f;
	}
	public void display()
	{
		System.out.println("Name:"+name+"\nID:"+id+"\nPercentage:"+per);
	}
	public static void main(String[] args) {
		Student s1=new Student(125, "Aaquib", 98.5f);
		s1.display();
		Student s2=new Student(95.5f, "Sheikh", 101);
		s2.display();
		Student s3=new Student();
		s3.display();
	}
}
