package Method;

public class Practiseall {
	// with return type with parameter(static)
	
/*	public static int division(int a, int b)
	{
		int c=a/b;
		return c;
		
		
	}
public static void main(String[] args) {
	int c=Practiseall.division(20, 2);
	System.out.println("Type 1 division = "+c);
}
*/
	
	// with return type with parameter(non static)
	
/*	public int division(int a, int b)
	{
		int c=a/b;
		return c;
		
	}
	public static void main(String[] args) {
		Practiseall obj = new Practiseall();
		int x =obj.division(90, 5);
		System.out.println("Type 1 division = " + x);
		
	}
	*/
	
	
	// without return type without parameter
	
/*	public void division()
	{
		int a=100, b=5;
		int c=a/b;
		System.out.println("Type 2 division = "+c);
		
	}
	public static void main(String[] args) {
		Practiseall obj = new Practiseall();
		obj.division();
		
	}
	*/
	
	// with return type without parameter
	
/*	public int division()
	{
		int a=250, b=10;
		int c= a/b;
		return c;
		
	}
	public static void main(String[] args) {
		Practiseall obj = new Practiseall();
		int x=obj.division();
		System.out.println("Type 3 division = "+x);
	}
	
	*/
	
	// without return type with parameter
   
	  public void division(int a, int b)
	  {
		  int c= a/b;
		  System.out.println("Type 4 division = "+c);
		  
	  }
public static void main(String[] args) {
	
	Practiseall obj = new Practiseall();
	obj.division(500, 2);
}
}
