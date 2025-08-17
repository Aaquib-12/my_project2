package Methods;

public class Type2add {
	// Type 2 - With return type without parameter
	public int addition()
	
	{
		int a = 15, b = 30;
		int c = a+b;
		return c;
		
		
	}
public static void main(String[] args) {
	Type2add obj2 = new Type2add();
	int c =obj2.addition();
	
	System.out.println("Type2 addition = " + c);
}
}
