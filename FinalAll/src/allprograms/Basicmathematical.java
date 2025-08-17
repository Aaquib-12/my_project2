package allprograms;

public class Basicmathematical {

	public static void main(String[] args) {
/*
 Basic salary = 15000
 Dearness allowance = 40% of basic salary
 HRA = 20% of basic salary
 Gross salary = ?
 */
		/*
		int BS = 15000;
		float DA = 0.4f * BS;
		float HRA = 0.2f * BS;
		double grosssalary = BS + DA + HRA;
		System.out.println("Gross Salary :" + grosssalary);
*/
		/* A - B = 1200km
		  m=km*1000;
                  cm=m*100
                  inch=cm/2.54;
                  ft=inch/12; 
                  */
	
		/*int km = 1200;
	double metre = km * 1000;
		double centi = metre * 100;
		double inch = centi/2.54;
		double ft = inch/12;
		System.out.println("Metre :" + metre + "\nCentimetre :" + centi + "\nInches :" + inch + "\nFeets :" + ft);
		        */
		
		// max marks = 100
		/*	int m1 = 95;
		int m2 = 90;
		int m3 = 72;
		float m4 = 65.5f;
		float m5 =  71.5f;
		
		double aggregate = m1 + m2 + m3 + m4 + m5;
		double per = aggregate/5;
		System.out.println("Aggregate :" + aggregate + "\nPercentage :" + per);
		*/
	
		/*
		// let temperature in far = 300degF	
		// formula for celcius = (f-32)*5.0/9.0
		int far = 300;
		double cel = (far-32)*5.0/9.0;
		System.out.println(cel);
		*/
		
		// let sp = 15000 profit = 2000 cp = ?
		
		/*
		int sp = 15000;
		int profit = 2000;
		int cp = sp - profit;
		double cp1 = cp/15;
		System.out.println(cp1);
		*/
	
		/*
		// length = 12.3 breadth = 17.5 radius = 3.5
		// area of rect = ? perimeter of rect = ? area of circle = ? cicumference of circle = ?
		
		float len = 12.3f;
		float breadth = 17.5f;
		float rad = 3.5f;
		
		double arearect = len * breadth;
		double perirect = 2 * (len + breadth);
		double areacir = 3.142 * rad * rad;
		double circumcir =  2 * 3.142 *rad;
		System.out.println("Area of Rectangle :" + arearect + "\nPerimeter of Rectangle :" + perirect + "\nArea of Circle :" + areacir + "\nCircumference of Circle :" + circumcir);
		*/
		
		/*
		int c  = 3;
		int d = 10;
		
		int temp = c;
		c = d;
		d = temp;
		System.out.println("C :"+ c + "\nD :" + d);
		
		*/
		//semi-perimeter of the triangle calculated as s = (a + b + c) / 2, 
		//Area = √(s * (s - a) * (s - b) * (s - c))
		
		double a = 25;
        double b = 30;
        double c = 40;

        // Calculate the semi-perimeter
        double s = (a + b + c) / 2;

        // Calculate the area using Heron's formula
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        // Display the result
        System.out.println("The area of the triangle is: " + area);
		
        
      
		
	}

}
