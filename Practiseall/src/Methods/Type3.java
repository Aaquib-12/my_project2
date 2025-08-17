package Methods;

public class Type3 {
// Type 3 = without returntype with parameter
	
	public void product(int a, int b)
	{
	System.out.println("Type 3 product =" + (a*b));	
	}
	public static void main(String[] args) {
		Type3 obj3 = new Type3();
		obj3.product(6,6);
		obj3.product('A','A');
	}
	}

