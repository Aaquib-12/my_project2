package allsession;

public class grosssalary {

	public static void main(String[] args) {
/*
basic salary = 10000
gross salary = basic salary + dearness allowance + house rent allowance

 */
		int BS = 10000;
	float DA = 0.4f*BS;
	float HR = 0.2f*BS;
	float GS = BS + DA + HR;
	System.out.println("Gross Salary :" + GS);
	
	float Basic = 12500f;
	float Dearness = (float)0.5*  Basic;
	float House = (float)0.2* Basic;
	float Gross = Basic + Dearness + House;
	System.out.println("Gross Salary :" + Gross);
		
		
	}

}
