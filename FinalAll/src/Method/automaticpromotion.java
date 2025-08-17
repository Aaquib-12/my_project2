package Method;

public class automaticpromotion {
	
/*	public void m1(char a)
	{
		System.out.println("I am Method m1:"+a);
	}  
	public void m1(int a)
	{
		System.out.println("I am Method m2:"+a);
	}
	public static void main(String[] args) {
		automaticpromotion obj = new automaticpromotion();
		obj.m1('z');
		
	}
	
	
	// parent child example where child will invoke bcoz of early binding
	
	
	public void m1(Object a)
	{
		
		System.out.println("I am method Object m1:"+a);
	}
	public void m1(String a)
	{
		
		System.out.println("I am method String m1:"+a);
	}
	public static void main(String[] args) {
		
		automaticpromotion s = new automaticpromotion();
		//s.m1("Hello");
		//s.m1(new Object());
		//s.m1(null);
	}
	*/
	
	// Ambiguity in method overloading
	
	
	public void add(int a, float b)
	{
		
		System.out.println("Sum 1:"+(a+b));
	}
	public void add(float a, int b)
	{
		
		System.out.println("Sum 2:"+(a+b));
	}
	public static void main(String[] args) {
		automaticpromotion s = new automaticpromotion();
		//s.add(12.5f, 10);
		//s.add(10, 15.5f);
		//s.add(10, 20);
	}
	}
