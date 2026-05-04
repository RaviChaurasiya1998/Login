package Day15;

import java.util.HashSet;
import java.util.Set;

public class CollectionSet {
	public static void main (String[]args) {
		Set<Integer> seta = new HashSet<Integer>();
        seta.add(10);
        seta.add(10);
        seta.add(30);

        System.out.println(seta);

        for (int num : seta) {
            System.out.print(num + " ");
        }
    }
}


