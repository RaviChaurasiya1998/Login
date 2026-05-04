package Day_5;

import Day_3_1.Reverse;

public class Pragram_Array_Reverse {
	
	
		static void reverse(int arr1[]) {
			for(int i=arr1.length-1;i>=0;i--) {
				
				System.out.print(arr1[i]+ " ");
			}
		}
		public static void main (String[]args) {
			
		int arr1[] = {10,20,30,40,50};
		
			reverse(arr1);
			
		}

	
		
		
	}


