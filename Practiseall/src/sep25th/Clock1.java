package sep25th;

public class Clock1 {

	// Constructor overloading
	
	int hr,min,sec;
	
	public Clock1()
	{
		hr=8;
		min=50;
		sec=45;
		
	}
	public Clock1(int hr)
	{
		this.hr=hr;
	}
	public Clock1(int hr, int min)
	{
		this.hr=hr;
		this.min=min;
	}
	public Clock1(int hr, int min, int sec)
	{
		this.hr=hr;
		this.min=min;
		this.sec=sec;
	}
	
	
	public void getClock()
	{
		System.out.printf("%02d:%02d:%02d",hr,min,sec);
		System.out.println();
	}
}
