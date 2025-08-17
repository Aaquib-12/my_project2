package Assignment1;

public class Assign1 {
public static void main(String[] args) {
	int sum = 0;
	int fivedig = 87654;
	int A1 = 87654%10;
	int B1 = 87654/10;
	int Sum1 = sum + A1;
	int A2 = B1%10;
	int B2 = B1/10;
	int Sum2 = sum + A2 ;
	int A3 = B2%10;
	int B3 = B2/10;
	int Sum3 = sum + A3;
	int A4 = B3%10;
	int B4 = B3/10;
	int Sum4 = sum + A4;
	int A5 = B4%10;
	int B5 = B4/10;
	int Sum5 = sum + A5;
	int sumall = Sum1 + Sum2 + Sum3 +Sum4 + Sum5;
	System.out.println("SUM1:" +Sum1 +"\nSUM2 :"+ Sum2 + "\nSUM3 :"+ Sum3 + "\nSUM4 :"+ Sum4 + "\nSUM5:"+ Sum5);
	System.out.println("SUMALL :" + sumall);
	
	// reverse number
/*
Take the number’s modulo by 10
Multiply the reverse number by 10 and add modulo value into the reverse number
Divide the number by 10
Repeat the above steps until the number becomes zero
number = 1234
remainder = 1234 % 10 = 4
reverse = 0 * 10 + 4 = 0 + 4 = 4
number = 1234 / 10 = 123

number = 123
remainder = 123 % 10 = 3
reverse = 4 * 10 + 3 = 40 + 3 = 43
number = 123 / 10 = 12
 */
	
}
}
