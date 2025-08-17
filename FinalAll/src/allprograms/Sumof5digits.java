package allprograms;

public class Sumof5digits {

	public static void main(String[] args) {
		  // sum of 5 digits
        
	       // int sum = 0;
	        
	      //  int num = 674;
	     
	        
	        /*
	     int extract1 = num%10;  // 4
	     int removelast1 = num/10; // 67
	     int sum1 = sum + extract1; // 4
	     
	     int extract2 = removelast1%10; //7
	     int removelast2 = removelast1/10; // 6
	     int sum2 = sum + extract2;// 7
	     
	     int extract3 = removelast2%10; // 6
	     int removelast3 = removelast2/10; //0
	     int sum3 = sum + extract3; //11
	     
	     int sumall = sum1 + sum2 + sum3;
	     System.out.println("SUM OF 3 DIGITS :" + sumall);
	     
	     */
	        
	        // sum of five digits let the number be 54321
	   
	        
	        /*
	        int sum = 0;
	        int num = 54321;
	        
	        int extract1 = num%10;
	        int remove1 = num/10;
	       int sum1 = sum + extract1;
	       
	       int extract2 = remove1%10;
	       int remove2 = remove1/10;
	       int sum2 = sum + extract2;
	       
	       int extract3 = remove2%10;
	       int remove3 = remove2/10;
	       int sum3 = sum + extract3;
	       
	       int extract4 = remove3%10;
	       int remove4 = remove3/10;
	       int sum4 = sum + extract4;
	       
	       int extract5 = remove4%10;
	       int remove5 = remove4/10;
	       int sum5 = sum + extract5;
	       
	       int sumall = sum1 + sum2 + sum3 + sum4 + sum5;
	       
	       System.out.println("sum of five digit is :" +sumall);
	    */
	        
	        /*       // let the 5 digit number be 98765 -- sum of 5 digits
	        
	        int sum = 0;
	        int extract0 = 98765;
	        int remove0 = 98765;
	        
	        int extract1 = extract0%10;
	        int remove1 = remove0/10;
	        int sum1 = sum + extract1;
	        
	        int extract2 = remove1%10;
	        int remove2 = remove1/10;
	        int sum2 = sum + extract2;
	        
	        int extract3 = remove2%10;
	        int remove3 = remove2/10;
	        int sum3 = sum + extract3;
	        
	        int extract4 = remove3%10;
	        int remove4 = remove3/10;
	        int sum4 = sum + extract4;
	        
	        int extract5 = remove4%10;
	        int remove5= remove4/10;
	       int sum5 = sum + extract5;
	        int sumall = sum1 + sum2 + sum3 + sum4 +sum5;
	        System.out.println("Sum of five digits is :" + sumall);
	    		   
	        */
	        
		// sum of first and last digit
		 /* 
		int num = 12345;
		int lastdigit = num%10;
		int firstdigit = num/10000;
		int sum = lastdigit + firstdigit;
		System.out.println("Last Digit :" + lastdigit + "\n First Digit :" + firstdigit);
		System.out.println("Sum of first digit & last digit:" + sum );
	       
			 */
		
		int num = 965432;
		int lastdigit = num%10;
		int firstdigit = num/100000;
		int sum = lastdigit + firstdigit;
		System.out.println("Sum of first digit & last digit is :" + sum);
		
		
		
	}

}
