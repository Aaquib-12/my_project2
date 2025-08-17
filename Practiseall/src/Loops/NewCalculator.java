package Loops;

import Methods.Calculator;

public class NewCalculator extends Calculator {
public void mul(int a, int b)
{
	System.out.println("Product :" + (a*b));
}
public static void main(String[] args) {
	NewCalculator c2 = new NewCalculator();
	c2.mul(12, 15);
	c2.sum(12, 15);
	c2.sub(15, 12);
}

}
