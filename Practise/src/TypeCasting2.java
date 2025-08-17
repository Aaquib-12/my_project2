
public class TypeCasting2 {

	public static void main(String[] args) {
//implicit
		char B = 'E';
		int C = B;
		System.out.println("b :" + B+ "\nc : "+ C);
		// IMPLICIT
		char F = 'G';
		int D = F;
		System.out.println("f :" + F + "\nd :" + D);
		// implicit
		char c = 'g';
		int d = c;
		System.out.println("D :" + c + "\nE : "+ d);
		//explicit
		int A = 0;
		char G = (char)A;
		System.out.println("a:"+ A + "\nb :" + G);
			// explicit
		int j = 67;
		char k =(char) j;
		System.out.println("J :"+ j + "\nK :" + k );
		// Explicit
		int l = 69;
		char m = (char)l;
		System.out.println("L : "+ l + "\nM :" + m );
		
		
		
	}

}
