package Method;

public class SimpleInterest {
	
	public void SimInt(int p, int t, int r)
	{
		int si=(p*t*r)/100;
		System.out.println(si);
	}
	public static void main(String[] args) {

		SimpleInterest  obj = new SimpleInterest();
		obj.SimInt(15000, 2, 10);
		
	}

}
