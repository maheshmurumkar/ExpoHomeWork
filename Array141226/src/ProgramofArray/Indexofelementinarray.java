package ProgramofArray;

public class Indexofelementinarray {

	public static void main(String[] args) {
		int[] arrayofint = {1,2,3,4,5,6,564,552,22,55,78};
		int key=55;
        int index=0;
		for(int i=0; i<arrayofint.length; i++) {
			if(arrayofint[i]==key) {
				index=i;
				break;
			}
		}
		System.out.println("the index of given num "+key+" is :"+index);
	}

}
