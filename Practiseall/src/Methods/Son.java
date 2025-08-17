package Methods;

public class Son extends Father {
	public void Property()
	{
		System.out.println("5BHK");
	}
	
	
	public static void main(String[] args) {
		Son obj = new Son();
		obj.Property();
		Father obj1 = new Son();
		obj1.Property();
	}

}
