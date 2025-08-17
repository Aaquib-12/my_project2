package Array;

public class StringExample {
public static void main(String[] args) {
	String s1 = "Hello";
	String s2= "Welcome";
	System.out.println(s1.concat(s2));
	s1 = s1.concat(s2);
	
	System.out.println(s1);
	
	StringBuilder s = new StringBuilder("Hello Welcome");
	s.reverse();
	System.out.println(s);
	
}
}
