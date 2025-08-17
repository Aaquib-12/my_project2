package allsession;

import java.util.Scanner;

public class areaofcircle {

	public static void main(String[] args) {
// area = 3.142 * radius * radius ;
		int Rad = 25;
		float Circlearea = 3.142f * Rad * Rad;
		System.out.println("Area of Circle:" + Circlearea);
		
		// radius = 28.5
		float radii = 28.5f;
		float Areacircle = 3.142f * radii * radii;
		System.out.println("Circle Area :" + Areacircle);
		//scanner radius
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter radius");
		int redi = scan.nextInt();
		float Areacirccle = 3.142f * redi * redi;

	}
}



