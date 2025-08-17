package allsession;

public class Distance {

	public static void main(String[] args) {
		// Distance = 1200km
		int Km = 1200;
		double Metre = Km * 1000;
		double Centimetre = Metre * 100;
		double Inch = Centimetre/2.54;
		double Feet = Inch/12;
		System.out.println("METRE : "+ Metre + "\nCENTIMETRE :" + Centimetre + "\nINCH :" + Inch + "\nFEET : "+ Feet);
		
	}

}
