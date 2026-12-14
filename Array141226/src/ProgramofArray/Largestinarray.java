package ProgramofArray;

public class Largestinarray {

	public static void main(String[] args) {
		int[] arrayofint = {1,2,3,4,5,6,564,552,22,55,78};
int max=0;
		for(int i:arrayofint) {
			if(i>max) {
				max=i;
			}
		}
		System.out.println("Largest element in array is: "+max);
	}

}
