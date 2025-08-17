package Method;

public class Bank1 {
	
	private int bankid = 1234;
	private long accountbalance=5000;
	
	public void getbalance(int bankid)
	{
		if(this.bankid==bankid)
			System.out.println("Account Balance:"+accountbalance);
		else
			System.out.println("Invalid Bank ID");
	}
	public void setbalance(int bankid, long amount)
	{
		if(this.bankid==bankid)
			accountbalance+=amount;
		else
			System.out.println("Invalid Bank ID");
	}

}
