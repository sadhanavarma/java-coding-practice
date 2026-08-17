package array;

public class MaximumOfArray {

	public static void main(String[] args) {
		
		int[] array = {25,10,45,30,15};
		
		int max = array[0];
		
		for(int i=1; i<array.length; i++) {
			if (array[i] > max) {
				max = array[i];
			}
		}
		System.out.println("The maximum number is: "+max);

	}

}
