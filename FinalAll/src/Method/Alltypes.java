package Method;

public class Alltypes {
	//  + + with return type with parameter
/*	int c;
	public int subtraction(int a, int b)
	{
		c=a-b;
		return c;
		
	}
public static void main(String[] args) {
	Alltypes obj = new Alltypes();
	int x=obj.subtraction(70, 30);
	System.out.println("Subtraction = "+x);   
	
}
*/
	
	// - - without return type without parameter
	
/*	public void subtraction()
	{
		int a=150,b=50;
		System.out.println("Subtraction = "+(a-b));
	}
	public static void main(String[] args) {
		Alltypes obj = new Alltypes();
		obj.subtraction();
	}
	*/
	
	// + - with return type without parameter
/*	int c;
	public int subtraction()
	{
		int a=1000, b=510;
		c=a-b;
		return c;
	}
	public static void main(String[] args) {
		
		Alltypes obj = new Alltypes();
		int x=obj.subtraction();
		System.out.println("Subtraction = "+x);
	}
	*/
	
	// - + without return type with parameter
	int c;
	public void subtraction(int a, int b)
	{
		System.out.println("Subtraction = "+(a-b));
	}
	public static void main(String[] args) {
		Alltypes obj = new Alltypes();
		obj.subtraction(1100, 100);
	}
}
