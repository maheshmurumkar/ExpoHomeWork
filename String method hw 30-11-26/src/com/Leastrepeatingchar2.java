package com;

public class Leastrepeatingchar2 {

	public static void main(String[] args) {
		String s = "aaaaaaaAAAUUUHHHHKKihhhhiwwwwwxxxhihwaaaabbbbbb";
		char[] arraychar = s.toCharArray();
		boolean[] isvisited = new boolean[s.length()];
		int k=s.length();
		char min=' ';
				for(int i = 0; i<arraychar.length; i++) {
				if(isvisited[i]==false) {	
					int count =1;
					
				for (int j =i+1; j< isvisited.length; j++) {
						
				if (arraychar[i]==arraychar[j]) {
					isvisited[j]=true;					
					count++;				
				}
			}		
				if(count<k) {
					k=count;
				
				min=arraychar[i];	
				}
		}				
		}
				System.out.println("The minimum reapeted CHAR is: "+min+" & is repeated: "+k+" times");		
	}
}
