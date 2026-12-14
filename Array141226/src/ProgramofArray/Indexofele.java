package ProgramofArray;

public class Indexofele {
	public static void main(String[] args) {
		
		int[] arrayofint = {1,2,3,4,5,6,564,552,22,55,78};
		int key=55;
		int result=SearchIndex(arrayofint,key);
		if(result!=0) {
			System.out.println("Index="+result);
		}
		else
		{
			System.out.println("Element Not Found");
		}
		
	}

	private static int SearchIndex(int[] arrayofint, int key) {
		int index=0;
		 for (int i : arrayofint) {
			if(i==key) {
				return index;
			}
			index++;
		}
		return 0;
	}
	
	
	
}