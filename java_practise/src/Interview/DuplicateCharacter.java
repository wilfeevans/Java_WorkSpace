package Interview;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacter {

	 // Find what are all the duplicate values in a string
	public static void main(String[] args) 
	{
	
		String str = "yeyeyeueuebvjnkvvkfdkffhhfeeoeoeoenLdfbdjfhd";
		Map<Character,Integer> map = new HashMap<>();		
		for(char c: str.toCharArray())
		{
			map.put(c,map.getOrDefault(c,0)+1);
			
		}
		
		for(Map.Entry<Character,Integer> value:   map.entrySet())
		{
			if(value.getValue()>1)
			{
				System.out.println(value.getKey() +"="+ value.getValue());
			}
		}
		
		
		
		  
		  
		   
		    
		   
		  
		
		
		

	}

}
