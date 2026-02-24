package InterviewPractise;

import java.util.HashMap;
import java.util.Map;

public class FrequencyLearn {

	public static void main(String[] args) 
	{
	    
		String str= "Lion Lion Tiger";
	
		Map<Character,Integer> map = new HashMap<>();
		for(char c :str.toCharArray())
		{
			  map.put(c,map.getOrDefault(c,0)+1);
			  
		}
		
		for(Map.Entry<Character,Integer> value: map.entrySet())
		{
			System.out.println(value.getKey() +"="+ value.getValue());
			
		}
        
       
	
	
	}

}
