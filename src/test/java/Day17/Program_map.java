package Day17;

import java.util.HashMap;
import java.util.Map;

public class Program_map {
	
	public static void main(String[]args) {
		Map<Integer,String> map=new HashMap<Integer, String>();
		map.put(-4, "A");
		map.put(3, "R");
		map.put(5, "C");
		map.remove(-4);
		System.out.println(map);
		System.out.println(map.get(5));
		
		
	}

}
