package Oct10;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo2 {

	public static void main(String[] args) {
		
		
		HashSet<String> hs  = new HashSet<String>();
		
	    System.out.println(hs.size());
		
	  System.out.println(hs.add("Java"));  
	  System.out.println(hs.add("Selenium"));  	
	  System.out.println(hs.add("TOSCA"));  	
	  System.out.println(hs.add("Live Tech")); 
	 System.out.println(hs.add("Live Tech")); 
	  System.out.println(hs.size());
	  System.out.println(hs);
	  
	  //using for each loop
	  
	  for(String temp:hs)
		  
	  {
		  
		  System.out.println(temp);
	  }
	  
	  
	  //using iterator
	  
	  Iterator<String>  it= hs.iterator();
	  
	  while(it.hasNext())
	  {
		  
		  System.out.println(it.next());
		  
	  }
	 
	}

}
