package sep25th;

public class Bank {
	
	// Encapsulation Example
	
	
private double balance = 15000;

public void getBalance(int pin)
{
   if(pin==9876)
   {
	   System.out.println("Account Balance:" + balance);
	   
   }
   else
   {
	   System.out.println("Invalid Pin Entered");
   }
}
   public void setBalance(int deposit)
   {
	   balance = balance + deposit;
   }
	
	
}
	
	


