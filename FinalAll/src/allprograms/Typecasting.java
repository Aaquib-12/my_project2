package allprograms;

public class Typecasting {

	public static void main(String[] args) {

	// implicit
		/*		
		char c ='A';
		int i = c;
		System.out.println("C :" + c +  "\nI :" + i);
*/		
	/*	
		char c ='A';
		int i = 'c';      // Here in o/p we will get ASCII value of 'c' which is 99 becoz c is in single quotaion
		System.out.println("C :" + c +  "\nI :" + i);
		*/
		
		// explicit
				
		/*		int j = 121;
		char k = (char)j;
		System.out.println("J :" + j + "\nK :" +k );
	*/
		/*		
		int x = 5;
		double y = x;
		System.out.println(y);   // o/p = 5.0
	*/	
		/*		
		int x = 10;
		char c = (char) x;
		System.out.println("X :" + x + "\nC : " + c);
		*/	
		
		/*		
		long l = 500000;
		float f = l;
		System.out.println(f);
		*/	
		/*		
		double d = 3.14;
		int x = (int) d;
		System.out.println(x);
		*/			
		/*
		char char10 = '1';
		int num10 = char10;
		System.out.println(num10);  // Output: 49
*/
		/*
		int num11 = 57;
		char char11 = (char) num11;
		System.out.println(char11);  // Output: 9
*/		
		/*	
		char char12 = '8';
		int num12 = char12;
		System.out.println(num12);  // Output: 56
		
		char char14 = '!';
		int num14 = char14;
		System.out.println(num14);  // Output: 33
*/	
		/*	
char a = '8';
int b = a;
System.out.println(b);

*/	
		/*	
	int a = 49;
	char b = (char) a;
	System.out.println(b);

*/	
		/*		int a = 90;
		char b = (char)a;
		System.out.println(b);/*	
		
		/*		int a = 122;
		char b = (char)a;
		System.out.println( b);
		*/	
		/*	
		char a = 'Y';
		int b = a;
		System.out.println(b);
		*/	
		/*	
		char a = '5';
		int b = a;
		System.out.println(b);
		*/
		/*
		long a = 500;
		float b = a;
		System.out.println(b); */
		
		float c = 504.5f;
		long d = (long) c;
		System.out.println(d);
		
		float a = 900.5f;
		double b = a;
		System.out.println(b);
		
		
	


		
		
	}

}
