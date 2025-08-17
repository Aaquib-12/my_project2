package allsession;

public class Reversenumber {

	public static void main(String[] args) {
int sum = 0;
int Num = 87654;
int A1 = 87654%10;
int B1 = 87654/10;
int Sum1 = sum + A1;
int A2 = B1%10;
int B2 = B1/10;
int Sum2 = sum + A2;
int A3 = B2%10;
int B3 = B2/10;
int Sum3 = sum + A3;
int A4 = B3%10;
int B4 = B3/10;
int Sum4 = sum + A4;
int A5 = B4%10;
int B5 = B4/10;
int Sum5 = sum + A5;
int Sumall = Sum1 + Sum2 + Sum3 + Sum4 + Sum5;
System.out.println("SUMOFFIVEDIGIT :" + Sumall);

	}

}
