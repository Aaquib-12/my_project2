package allsession;

public class typecasting {

	public static void main(String[] args) {
		// implicit
		char a = 'A';
		int B = a;
		System.out.println("M :" + a + "\n N :" + B);
		
		// implicit
		char x = 'D';
		int Y = x ;
		System.out.println("O :" + x + "\n P :"   + Y);
		
		// implicit examples of ""
		char f = 'F';
		int g = 'G';
		System.out.println("VC : " + f + "\n VA : " + g );
		
		char K = 'k';
		int L = 'l';
		System.out.println("VB :" + K + "\n VC :"   + L);
		
		char U = 'u';
		int V = '2';
		System.out.println("VD :" + U + "\n VD :" + V );
		
		// explicit
		int R = 65;
		char S = (char)R;
		System.out.println("RA :" + R + "\n SA :" + S );
		
		int r = 121;
		char n = (char) r;
		System.out.println("rA : " + r + "\n nA : " + n);
// explicit examples with ""
		int RS = 120;
		char RB = 'R';
		System.out.println("RV :" + RS +"\n RBA :"+ RB);
		
		int RC = 118;
		char RX =  8;
		System.out.println("RCA:" + RC +"\n RXA : "+ RX   );
		
		
		
	}

}
