package Method;

public class Bank {

private long bankid = 1234;
private double accountbalance = 2000;

public void getbalance(long bankid )
{
	
	if(this.bankid==bankid)
System.out.println("Account Balance : " + accountbalance);
	else
		System.out.println("Invalid Bank ID");
		
}

public void setbalance(int bankid, float amount)
{
	if(this.bankid==bankid)
	accountbalance+= amount;
	else
		System.out.println("Invalid Bankid");
	
	
}
	
	
}


















































































































