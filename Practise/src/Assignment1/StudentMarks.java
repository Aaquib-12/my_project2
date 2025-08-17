package Assignment1;

public class StudentMarks {

	public static void main(String[] args) {

// Aggregate = M1 + M2 + M3 + M4 + M5
		int Maths = 85;
		int Science = 70;
		int English = 80;
		int Hindi = 90;
		int History = 55;
		int aggr = Maths + Science + English + Hindi + History;
		float per = aggr/5f;
		System.out.println("Aggregate :" + aggr + "\nPercentage :" + per);
 // Temperature = 97 degree F
		// Formula = cent=5.0/9.0*(temp-32);
		float temp = 97f;
		float Cent = (float) (5.0/9.0) * (temp - 32);
		System.out.println("Centigrade Degree:" + Cent);
		
		/*Selling Price = 2500
		  Profit = 400
		  Formula = cp=sp-profit
		  cp=cp/15	
				
				
				*/
		int SP = 2500;
		int profit = 400;
		int CP = SP - profit;
		int CP1 = CP/15;
		System.out.println("Cost Price :" + CP1);
		
		/*
		 Length = 20.5
		 Breadth = 15
		 Radius = 12.5
		 Area of Circle  = 3.142 * radius * radius
		 Circumference = 2 * 3.142 * radius
		 Area of rectangle = l * w
		 Perimeter of rectangle = 2 * (l + w)
		
		 */
		float L = 20.5f;
		float B = 15f;
		float R = 12.5f;
				float area = 3.142f * R * R;
		float cir =  (2 * 3.142f * R);
		float arearec = L * B;
		float peri = 2f * (L + B);
		System.out.println("AreaOfCircle :" + area +"\nCircumference:" + cir + "\nAreaOfrectangle: " + arearec + "\nPerimeter:" + peri);
		
		
		// Two Inputs interchange
		int H = 12;
		int I = 10;
		System.out.println("h :" + I + "\ni :" + H);
		
		// Area Of Triangle
		//area= sqrt(M*(M-x)*(M-y)*(M-z))
		float x = 152225.5f;
		float y  = 152225.5f;
		float z = 82564.8f;
		float M = (x + y + z)/2f;
		double trgarea = Math.sqrt (M*(M-x)*(M-y)*(M-z)); 
		System.out.println("Perimeteroftriangle:" + M);
		System.out.println("AreaofTriangle :" + trgarea);
		
		//Area of Triangle
		// area = sqrt (M*(M-p)*(M-q)*(M-r))
		
		float p = 14.5f;
		float q = 12.0f;
		float r = 12.5f;
		float v = (p + q +r)/2f;
		System.out.println("periv:" + v);
		double Tarea = Math.sqrt(v*(v-p)*(v-q)*(v-r));
		System.out.println("TRarea:" + Tarea);
		
		
		// Area of Triangle
		float u = 20.5f;
		float l = 23f;
		float w = 27.5f;
		float ab = (u + l + w);
		float AT =(float) Math.sqrt(ab *(ab-u)*(ab-l)*(ab-w));
		System.out.println("peri: " + ab);
		System.out.println("AREA :" + AT);
	
		// sum of three digit of a number
		int sum = 0;
		int threedig = 674;
		int N1 = 674%10;
		int M1 = 674/10;
		int Sum1 = sum + N1;
		int N2 = M1%10;
		int M2 = M1/10;
		int Sum2 = sum + N2;
		int N3 = M2%10;
		
		int Sum3 = sum + N3;
		
		System.out.println("SUM1 :" + Sum1);
		System.out.println("SUM2 :" + Sum2);
		System.out.println("SUM3 :" + Sum3);
		System.out.println("SUM3 :" + Sum3);
		System.out.println("SUM3 :" + Sum3);
	
		
 

	}

	

}
