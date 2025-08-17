package oct28;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo3 {

	public static void main(String[] args) {

		HashMap<String, Integer> hMap= new HashMap<String, Integer>();
		
		
		hMap.put("John", 89);
		hMap.put("Adam", 75);
		hMap.put("Zen", 80);
		hMap.put("Max", 99);
		
		System.out.println(hMap.get("John"));
		System.out.println(hMap);
		
		
		Set<Entry<String, Integer>> entries= hMap.entrySet();
		
		//using for each loop
		
	/*	for(Entry<String, Integer> entry: entries)
		{
			System.out.println(entry.getKey()+"----"+entry.getValue());
		}
		*/
		
		
		
		//using iterator
		
		Iterator<Entry<String, Integer>> it= entries.iterator();
		
		Entry<String, Integer> entry=null;
		
		while(it.hasNext())
		{
			
			entry =it.next();
			System.out.println(entry.getKey()+"----"+entry.getValue());
		}
		
		
	}

}
