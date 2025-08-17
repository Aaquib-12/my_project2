package allsession;

public class Profit {

	public static void main(String[] args) {
/*
 selling price = 2500
 Profit = 500
 
 */
		int SP = 2500;
		int Profit = 500;
	float cp = (float)SP - Profit;
		float CP = (float)SP/15;
	System.out.println("Costprice :" + CP);
	/*
	 area = w * l
	 perimeter = 2(l + w)
	 cir = 2 *3.142* rad
	 area of cr = 3.142 * r * r
	  */
	 int Length = 35;
	 int Width = 20;
	 float Radi = 25.5f;
	  int Arearect = Length * Width;
	  int Peri = 2*(Length + Width);
	  float Areacir = 3.142f * Radi * Radi;
	  float circum = 2 * 3.142f * Radi;
	  System.out.println("Areaofrectangle :" + Arearect + "\nArea of circle :"+ Areacir);
	  
	
	
	}

}
