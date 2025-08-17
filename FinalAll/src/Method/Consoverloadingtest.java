package Method;

public class Consoverloadingtest {
	public static void main(String[] args) {
		Consoverloading obj = new Consoverloading();
		Consoverloading s1= new Consoverloading();
		s1.display();
		Consoverloading s2= new Consoverloading(1234,"Ahmed",99.5f);
		s2.display();
		Consoverloading s3= new Consoverloading(99.4f,"Sheikh",124);
		s3.display();
		
	}

}
