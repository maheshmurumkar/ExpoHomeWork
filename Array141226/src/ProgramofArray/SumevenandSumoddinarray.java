package ProgramofArray;

public class SumevenandSumoddinarray {

	public static void main(String[] args) {
		int[] arrayofint = {1,0,22,-3,4,5,-6,564,0,552,-22,55,78,-34};
		
		int evenadd=0;
		
		int oddadd=0;
		for(int i:arrayofint) {
			
			if(i>=0&&i%2==0) {
			evenadd=evenadd+i;
			}
			
			if(i>=0&&i%2!=0) {
				oddadd=oddadd+i;
			}	
		}
		System.out.println("Total Addition of even number is: "+evenadd);
		System.out.println("Total Addition of odd number is: "+oddadd);
	}
}
