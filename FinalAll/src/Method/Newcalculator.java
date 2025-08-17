package Method;

import Constructor.Calculator;


public class Newcalculator extends Calculator {
 private void mul(int a, int b)
{
	System.out.println("Product:"+(a*b));
	
}
public static void main(String[] args) {
	Newcalculator obj = new Newcalculator();
	obj.mul(10, 5);
	obj.sum(10,10);
	obj.sub(50, 10);
}
}
