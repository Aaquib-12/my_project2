package Methods;

public class Bank {
	private float accountbalance = 90000;
	private long bankid =1234;
	public void getbalance(long bankid)
	{
		if(this.bankid==bankid)
			System.out.println("Account Balance :" + accountbalance);
		else
			System.out.println("Invalid BankId");
		
	}
	
	public void setbalance(long bankid, float amount)
	{
		if(this.bankid==bankid)
			accountbalance+= amount;
		else
			System.out.println("Invalid BankId");
		
	}
	
}
