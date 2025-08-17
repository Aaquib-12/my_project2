package Sep26th;

import sep25th.Marks;

public class Leaves extends Marks{
	
int cl,sl;
	
	public void setLeaves(int cl, int sl)
	{
		this.cl=cl;
		this.sl=sl;
		
	}
	
	public void getLeaves()
	{
		System.out.println("Total Leaves:"+(cl+sl));
	}
	

}
