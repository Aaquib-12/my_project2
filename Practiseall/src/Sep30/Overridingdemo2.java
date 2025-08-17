package Sep30;

public class Overridingdemo2 {

	public static void main(String[] args) {
		
		//Child c = new Child();
		//c.setX(10);
		//c.showAll();

	//	Parent p = new Parent();
	//	p.setX(10);
	//	p.showAll();
		
	//	Parent p = new Child();
	//	p.setX(10);
	//	p.showAll();
		
		Child c = new Child();
		c.setX(10);
		c.putX(20);
		c.showAll();
		c.greet("John");
		
	}

}
