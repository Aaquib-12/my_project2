package Arrays;

public class Stringexample {

	public static void main(String[] args) {
String S1 = "Hello";
String S2 = "Welcome";
System.out.println(S1.concat(S2));
S1 = S1.concat(S2);
System.out.println(S1);
StringBuilder s = new StringBuilder("Hello Welcome");
s.reverse();
System.out.println(s);
	}

}
