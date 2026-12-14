package ProgramofArray;

public class CountelementType {
	public static void main(String[] args) {
		int[] arrayofint = {1,0,22,-3,4,5,-6,564,0,552,-22,55,78,-34,};
		
		int pcount=0;
		int zerocount=0;
		int negativecount=0;
		for(int i:arrayofint) {
			if(i>0) {
				pcount++;
			}else
			if(i==0) {
				zerocount++;
			}
			else {
				negativecount++;
			}
			
		}
		if(zerocount>0) {
			System.out.println("The count of zeroes in array is :"+zerocount);
		}else {
			System.out.println("NO zeroes found");
		}
		
		if(pcount>0) {
			System.out.println("The Positive number present in array are :"+pcount);
		}else {
			System.out.println("No positive number found");
		}
		
		if(negativecount>0) {
			System.out.println("The Negative number present in array are :"+negativecount);
		}else {
			System.out.println("NO negative found");
		}
	}

}
