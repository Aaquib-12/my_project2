package Method;

public class Consoverloading {
	
	private int id;
	private String name;
	private float per;
	
	 public Consoverloading()
	{
		System.out.println("I am in constructor without parameter");
		id=123;
		name="golu";
		per=99.7f;
		
	}
	
	public Consoverloading(int id, String name, float per)
	{
		System.out.println("I am in constructor with parameter");
		this.id=id;
		this.name=name;
		this.per=per;
	}
	public Consoverloading(float per, String name,int id )
	{
		System.out.println("I am in constructor with parameter");
		this.id=id;
		this.name=name;
		this.per=per;
	}
	public void display()
	{
		System.out.println("Name:"+name +"\nID:"+id + "\nPercentage:"+per);
	}
	public static void main(String[] args) {
		Consoverloading s1= new Consoverloading();
		s1.display();
		Consoverloading s2= new Consoverloading(1234,"Ahmed",99.5f);
		s2.display();
		Consoverloading s3= new Consoverloading(99.4f,"Sheikh",124);
		s3.display();
	}
}
