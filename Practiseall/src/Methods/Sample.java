package Methods;

public class Sample {
	public void m1(Object a)
	{
		System.out.println("I am m1 method Object method :"+ a);
	}
	public void m1(String a)
	{
		System.out.println("I am m1 method String method :"+ a);
	}
	public void add(int a, float b)
	{
		
		System.out.println("Sum1 :" + (a+b));
	}
	
	public void add(float a, int b)
	{
		
		System.out.println("Sum2 :" + (a+b));
	}

	
	
public static void main(String[] args) {
	Sample s = new Sample();
	/*s.m1("Hello"); //---> String
	s.m1(new Object());// ---> object
    s.m1(null); // = Null is for both string and object
    // Here only child(string) will invoke
      */ 
     s.add(12.5f, 12);
     s.add(13, 12.5f);
    // s.add(12, 13);  // ambiguity problem(It is not understanding which method to select 1st or 2nd)
   //  s.add(12.5f, 20.5f);//(not applicable expecting float,integer)
}
}
