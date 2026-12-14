package ProgramofArray;

public class SomeofEle {

	public static void main(String[] args) {
		int[] arrayofint = {1,2,3,4,5,6};
		int add=0;
		
		for (int i:arrayofint) {
			add= add+i;
		}
		System.out.println("the addition of element in array is :"+add);
	}

}
