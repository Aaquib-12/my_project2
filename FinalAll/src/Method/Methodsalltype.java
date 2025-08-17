package Method;

public class Methodsalltype {
	
	// with return type with parameter
/*	int c;
	public int divide(int a, int b)
	{
		c= a/b;
		return c;
	}
	public static void main(String[] args) {
		
		Methodsalltype obj = new Methodsalltype();
		int x =obj.divide(100,2);
		System.out.println("Type 1 = "+x);
		
	}
*/

	// without return type without parameter
	
/*	public void divide()
	{
		int a=100, b=5;
		int c= a/b;
		System.out.println("Type 2 = "+c);
	}
	public static void main(String[] args) {
		Methodsalltype obj = new Methodsalltype();
		obj.divide();
	}
	
	*/
	
	
	// with return type without parameter
/*	int c;
	public int divide()
	{
		int a=1000, b=2;
		int c=a/b;
		return c;
		
	}
	public static void main(String[] args) {
		Methodsalltype obj = new Methodsalltype();
		int x=obj.divide();
		System.out.println("Type 3 = "+x);
	}
	
	*/
	
	
	//without return type with parameter
/*  int c;
	public void divide(int a, int b)
	{
	c=a/b;
	System.out.println("Type 4 = "+c);	
	}
	public static void main(String[] args) {
		Methodsalltype obj = new Methodsalltype();
		obj.divide(2000, 5);
	}
	*/
	
	//with return type with parameter(static)
	
/*	
	public static int divide(int a, int b)
	{
		int c=a/b;
		return c;
		
	}
	public static void main(String[] args) {
	
		int x=Methodsalltype.divide(200, 20);
		System.out.println("Type1 Static = "+x);
	}
	
	*/
	
	
	//with return type without parameter(static)
	
	
/*	public static int divide()
	{
		int c;
		int a=100, b=5;
		c=a/b;
		return c;
		
	}
	public static void main(String[] args) {
		
		int x = Methodsalltype .divide();
		System.out.println("Type2 Static = "+x);
	}
	*/
	
	
	
	//without return type without parameter(static)
	
/*	
	
	public static void divide()
	{
	int c, b=1000, a=2;
	
	c=b/a;
	System.out.println("Type3 static "+c);
		
	}
	public static void main(String[] args) {
		Methodsalltype .divide();
	}
	
	*/
	
	//without return type with parameter(static)
	
/*	public static void divide(int a, int b)
	{
		int c;
		c=a/b;
		System.out.println("Type 4 static = "+c);
		
	}
	public static void main(String[] args) {
		Methodsalltype.divide(200, 5);
	}
	
	*/
}
