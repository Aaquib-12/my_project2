package EarlyBinding;

public class Sample1 {
	
	public void abc(Parent p)
	{
		p.m1();
		
	}
	public void abc(Child c)
	{
		c.m2();
	}
	public static void main(String[] args) {
		Sample1 s1 = new Sample1 ();
		Parent p = new Parent();
		Child c = new Child();
	//	s1.abc(c);
	//	s1.abc(p);
		Parent pc = new Child();
		s1.abc(pc);
	}
}
