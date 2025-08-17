package Constructor;

public class Sampleoverloading {
	
public void m1()
{
	System.out.println("I am method 1 : ");
}
public void m1(int a)
{
	System.out.println("I am method 2 : "+a);
}
public void m1(char a)
{
	System.out.println("I am method 2 : "+a);
}
public static void main(String[] args) {
	
	//Sampleoverloading  s = null;
	Sampleoverloading  s = new Sampleoverloading();  
	s.m1();
	s.m1(9);
	s.m1('a');
      
}

}
