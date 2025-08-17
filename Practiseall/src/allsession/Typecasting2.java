package allsession;

public class Typecasting2 {

	public static void main(String[] args) {
// implicit
		char c = 'A';
		int i = c;
		System.out.println("C :" + c + "\n I : " + i);
		// explicit
		int j = 121;
		char k =(char) j;
		System.out.println("J :" + j + "\n K :" + k);
	}

}
