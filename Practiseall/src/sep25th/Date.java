package sep25th;

public class Date {
	
	// Method Overloading
	
	private int date, month, year;
	
	public void setDate(int date)
	{
		this.date=date;
	}
	public void setDate(int date, int month)
	{
		this.date=date;
		this.month=month;
	}
	public void setDate(int date, int month, int year)
	{
		this.date=date;
		this.month=month;
		this.year=year;
	}
	public void getDate()
	{
		System.out.printf("%02d:%02d:%04d",date,month,year);
	}
}
