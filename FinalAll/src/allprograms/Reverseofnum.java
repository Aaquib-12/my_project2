package allprograms;

public class Reverseofnum {

	public static void main(String[] args) {

		
		// reverse formula = reverse*10 + remainder
		
		/*	int num = 1234;
		int reverse0 = 0;
		int extract0 = 1234;
		
		int extract1 = extract0%10;
		int remove1 = extract0/10;
		int reverse1 = reverse0 *10 + extract1;
		
		int extract2 = remove1%10;
		int remove2 = remove1/10;
		int reverse2 = reverse1 *10 + extract2;
		
		int extract3 = remove2%10;
		int remove3 = remove2/10;
		int reverse3 = reverse2 * 10 + extract3;
		
		int extract4 = remove3%10;
		int remove4 = remove3/10;
		int reverse4 = reverse3 * 10 + extract4;
	
		
		/*
		 steps to reverse a number
		 1. first do modulo of the number and we will get last digit which is remainder
		 2. then divide the number by 10 from which we will get the  num for next iteration
		 3. formula for reverse of num = reverse *10 + remainder
                  Here initialyy reverse will be zero
                  remainder will be modulo value
                  repeat the process according to the number of digits
                  
        
		 
		
		System.out.println("Reverse of Number is :" + reverse4);
		 */
		
		/*
		int num = 4567;
		int reverse = 0;
		int extract0 = 4567;
		
		int extract1 = extract0%10;
		int remove1 = extract0/10;
		int reverse1 = reverse*10+extract1;
		
		int extract2 = remove1%10;
		int remove2 = remove1/10;
		int reverse2 = reverse1*10 + extract2;
		
		int extract3 = remove2%10;
		int remove3 = remove2/10;
		int reverse3 = reverse2*10 + extract3;
		
		int extract4 = remove3%10;
		int remove4 = remove3/10;
		int reverse4 = reverse3*10 + extract4;
		
		System.out.println("Reverse of number 4567 is: "+ reverse4);
		
		*/
		
		int num = 9876;
		int reverse = 0;
		int extract0 = 9876;
		
		int extract1 = extract0%10;
		int remove1 = extract0/10;
		int reverse1 = reverse *10 + extract1;
		
		int extract2 = remove1%10;
		int remove2 = remove1/10;
		int reverse2 = reverse1 *10+ extract2;
		
		int extract3 = remove2 %10;
		int remove3 = remove2/10;
		int reverse3 = reverse2 *10+ extract3;
		
		int extract4 = remove3%10;
		int remove4 = remove3/10;
		int reverse4 = reverse3 *10 + extract4;
		
		System.out.println("Reverse of number 9876 is :" + reverse4);
		
		
		
		
		
	}

}
