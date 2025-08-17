package allsession;

import java.util.Scanner;

public class Radiuscirclescanner {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter Radius");
int radius = scan.nextInt();
float area = 3.142f * radius * radius; 
System.out.println("Area of circle :" + area);
	}

}
