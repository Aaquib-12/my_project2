package Method;

public class Bank2 {
	private long accountbalance = 15000;
	private int bankid =1234;
	
	public void getbalance(int bankid)
	{
		if(this.bankid==bankid)
			System.out.println("Account Balance:"+accountbalance );
		else
			System.out.println("Invalid Bank ID");
	}
	public void setbalance(int bankid, float amount)
	{
		if(this.bankid==bankid)
			accountbalance+=amount;
		else
			System.out.println("Invalid Bank ID");
	}
	
}
