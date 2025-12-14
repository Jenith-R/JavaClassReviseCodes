package day24;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapClass {

	public static void main(String[] args) {
		
////		Creating Map
		
		Map<Integer,String> mp=new LinkedHashMap<Integer,String>();
		
////		Adding Keys and Values to Map		
		
		mp.put(100, "Jenith");
		mp.put(200,"Pavithra");
		mp.put(300,"Magizh");
		mp.put(100, "Jeni");

////		Finding the Size
		
		int size = mp.size();
		System.out.println(size);

////		Finding the Key
		
		boolean containsKey = mp.containsKey(200);
		System.out.println(containsKey);

////		Finding the Value
		
		boolean containsValue = mp.containsValue("Jenith");
		System.out.println(containsValue);

////		Finding the Value using get method of Key
		
		String s = mp.get(300);
		System.out.println(s);

////		Finding the KeySet		
		
		Set<Integer> keySet = mp.keySet();
		System.out.println(keySet);
		
////		Finding the Values

		Collection<String> values = mp.values();
		System.out.println(values);

////		Finding the EntrySet
		
		Set<Entry<Integer, String>> entrySet = mp.entrySet();
		
		for(Entry<Integer, String> x:entrySet) {
			
//		To get all the Key and Value pairs
			
			System.out.println(x);
			
//			To get all the Key pairs
			
				System.out.println(x.getKey());
				
//				To get all the Value pairs
				
				System.out.println(x.getValue());
			
		}
	
	}

}
