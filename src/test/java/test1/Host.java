package test1;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Host {
	public static void main (String[]args) {
		
		List<Number> al=List.of(12, 67, 90, 190, 857, 56.60, 67, 789, 190, 4589, 100, 34.56,90);
		List<Number>newal=al.stream().distinct().collect(Collectors.toList());
		System.out.println(newal);
		
		
		
		
	}

}
