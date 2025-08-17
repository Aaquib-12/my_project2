package Oct10;

import java.util.ArrayList;

public class ArrayListDemo2 {

	public static void main(String[] args) {

       ArrayList <Integer> al = new ArrayList <Integer>();
		
		//System.out.println(al.size());
	
		al.add(100);
		//al.add(200.33);		
		al.add(300);
		al.add(400);
		al.add(500);
		//al.add("Live Tech");
		System.out.println(al.size());
		al.add(100);
		//al.add(200.33);		
		al.add(300);
		al.add(400);
		al.add(500);
		//al.add("Live Tech");
		al.add(3,5000);
		System.out.println(al.size());
		
		
		for(int i=0;i<al.size();i++)
		{
			
			System.out.println(al.get(i));
		}
		
		
		
	/*	System.out.println("Using for each loop");
		for(int temp: al)
		{
			
			System.out.println(temp);
		}
		*/
		
		
	}

}
