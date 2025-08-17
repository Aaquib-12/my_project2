package oct28;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapwgileloop {

	public static void main(String[] args) {
		
		Map<String, Integer> hMap= new HashMap<String, Integer>();
		
		
		hMap.put("Virat", 100);
		hMap.put("Rohit", 200);
		hMap.put("KL", 50);
		hMap.put("Idli", 0);
		
		
		Set<Entry<String, Integer>> entries= hMap.entrySet();
	    
		Iterator<Entry<String, Integer>> it= entries.iterator();
		
		Entry<String, Integer> entry=null;
		
		while(it.hasNext())
		{
			entry=it.next();
			System.out.println(entry.getKey()+"--"+entry.getValue());
		}
		
		
	}

}
