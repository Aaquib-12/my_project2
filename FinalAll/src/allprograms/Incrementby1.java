package allprograms;

public class Incrementby1 {

	public static void main(String[] args) {

	/*	int  num = 12345;
		int newnum = 0;
		int digit1 = (num/10000 + 1) %10;
		int digit2 = (num/1000 + 1)%10;
		int digit3 = (num/100+ 1)%10;
		int digit4 = (num/10 + 1) %10;
		int digit5 = (num%10 + 1) %10;
		
		newnum = digit1 * 10000 + digit2 * 1000 + digit3 * 100 + digit4 *10 + digit5;
		
		System.out.println("New Number after increment by 1 :" + newnum);
		
		*/
		
		/*
		int num = 12391;
		
		int digit1 = (num/10000 + 1) %10;
		int digit2 = (num/1000 + 1) %10;
		int digit3 = (num/100 + 2) %10;
		int digit4 = (num/10 + 1) %10;
		int digit5 = (num%10 + 1) %10;
		
		int newnum = digit1*10000 + digit2 *1000 + digit3 * 100 + digit4 * 10 + digit5;
		
		System.out.println("New number for 12391 is :" + newnum);
		
		*/
		
		int num = 56931;
		
		int digit1 = (num/10000 + 1)%10;
		int digit2 = (num/1000 + 2)%10;
		int digit3 = (num/100 + 1)%10;
		int digit4 = (num/10 + 1)%10;
		int digit5 = (num%10 + 1)%10;
		int newnum = digit1 * 10000 + digit2* 1000 + digit3*100 + digit4*10 + digit5;
		System.out.println("New number for 56931 is :" + newnum);
				
		
		
	}

}
