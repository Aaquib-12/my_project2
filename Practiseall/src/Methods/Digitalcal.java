package Methods;

public class Digitalcal extends Calculator {
	public void mul(int a , int b)
	{
	System.out.println(a+ " + "+b+" = " + (a*b));
	}
	/*protected void sum(int a, int b)
	{
		System.out.println(a+ " + "+b+" = " + (a+b));
	}*/
	public static void main(String[] args) {
		Digitalcal cal = new Digitalcal();
		cal.sum(10, 20);
		cal.mul(10, 20);
	}
	}
	


