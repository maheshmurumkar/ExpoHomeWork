package ProgramofArray;

public class Avgofelementinarray {
	
	public static void main(String[] args) {
		int[] arrayofint = {1,2,3,4,5,6};
		double add=0;
		double avg=0;
		
		for (int i:arrayofint) {
			add= add+i;
					
		}
		avg=(add/arrayofint.length);
	
		System.out.println("The average of element in array is :"+avg);
	}

}
