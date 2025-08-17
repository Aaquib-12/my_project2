package oct28;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapforeach {

	public static void main(String[] args) {

		
		Map<String, Integer>  hMap = new HashMap<String, Integer>();
		
		hMap.put("Virat", 100);
		hMap.put("Rohit", 200);
		hMap.put("KL", 50);
		hMap.put("Idli", 0);
		
		
		System.out.println(hMap.get("Virat"));
		System.out.println(hMap);
		
		Set<Entry<String, Integer>> entries= hMap.entrySet();
		
		//using of each loop
		
		for(Entry<String, Integer> entry: entries)
		{
			
			System.out.println(entry.getKey()+"----"+entry.getValue());
		}
		
		
	}

}
