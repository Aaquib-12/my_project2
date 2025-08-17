package Methods;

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
	Parent p = new Parent();
	Child c = new Child();
	Sample1 s = new Sample1();
	Parent pc = new Child();// Here earlybinding is happening so it is compile time(Parent will print)
	//s.abc(c);
	//s.abc(p);
	s.abc(pc);
}
}
