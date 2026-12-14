package ProgramofArray;

public class Evenelearray {
	public static void main(String[] args) {
		int[] arrayofint = {1,22,3,4,5,6,564,552,22,55,78};
		
		int evencount=0;
		
		for(int i:arrayofint) {
			if(i%2==0) {
				evencount++;
			}
		}
		if(evencount>0) {
			System.out.println("The even number present in array are :"+evencount);
		}
	}

}
