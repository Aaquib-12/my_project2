package Assignment1;

public class GrossSalary {

	public static void main(String[] args) {

		
		// gross salary = Basic salary + DA + HRA
		
		float Basicsalary = 15000;
		float PF = 0.8f * Basicsalary;
		float DA = 0.4f * Basicsalary;
		float HRA = 0.2f * Basicsalary;
		float grosssalary = Basicsalary + DA + HRA;
		System.out.println("Dearness Allowance: " + DA);
		System.out.println("House Rent Allowances :" + HRA);
		System.out.println("Provident Fund :" + PF);
		System.out.println("Gross Salary :" + grosssalary);
		// net salary = gross salary - (InT - PF - PT)
		float PT = 0.4f * Basicsalary;
		float InT = 0.5f * Basicsalary;
		float netsalary = grosssalary + (InT - PF - PT);
		System.out.println("Professional Tax :" + PT);
		System.out.println("Income Tax :" + InT);
		System.out.println("Net Salary :" + netsalary);

		
		
		
	}

}
