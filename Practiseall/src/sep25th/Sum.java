package sep25th;

public class Sum {

	// static polymorphism or method overloading
	
	
	public void add(int x, int y)
	{
		
		System.out.println("Sum is "+(x+y));
	}
	public void add(double x, double y)
	{
		
		System.out.println("Sum is "+(x+y));
	}
	public void add(long x, long y, long z)
	{
		
		System.out.println("Sum is "+(x+y));
	}
}
