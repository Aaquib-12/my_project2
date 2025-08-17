package Methods;

public class Type4 {
// type 4 with return type with parameter
	public int product(int a, int b)
	{
		return a*b;
	}
	public static void main(String[] args) {
		Type4 obj4 = new Type4();
		int c = obj4.product(16,16 );
		System.out.println("Type4 Product =" + c);
	}
}
