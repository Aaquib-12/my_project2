package Methods;

public class Type3add {
	// Type 3 = without returntype with parameter
	
	public void addition(int a, int b)
	{
		System.out.println("Type3 addition = " + (a+b));
		
	}
	public static void main(String[] args) {
		Type3add obj3 = new Type3add();
		obj3.addition(15,30);
		
	}
}
