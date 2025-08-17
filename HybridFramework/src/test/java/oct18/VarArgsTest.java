package oct18;

public class VarArgsTest {

	public static void main(String[] args) {

		Sum obj= new Sum();
		obj.add(10,20);
		obj.add(10,20,30);
		obj.add(10,20,30,10,20,30,10,20,30);
	}

}
