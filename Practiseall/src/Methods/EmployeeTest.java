package Methods;

public class EmployeeTest {

	public static void main(String[] args) {
Employee emp = new Employee();
emp.search(124);
emp.search("Aaquib");
emp.search(124, "Aaquib");
emp.search("Aaquib",124);
	}

}
