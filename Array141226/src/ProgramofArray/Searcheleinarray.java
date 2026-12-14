package ProgramofArray;

public class Searcheleinarray {
public static void main(String[] args) {
	int[] arrayofint = {1,22,3,4,5,6,564,552,22,55,78};
	int find =22;
	int count=0;

	for(int i:arrayofint) {
		if(i==find) {
			count++;
		}
	}
	if(count>0) {
		System.out.println("The element :"+find+" is fond "+count+" times");
	}
}
}
