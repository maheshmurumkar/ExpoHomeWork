package com;

public class Mostrepeatingchar {

	public static void main(String[] args) {
		String s = "aaaaaaaAUHKihiwwwwwwwwwwwwwwwwwwwwwxhihwaaaabbbbbb";
		char[] arraychar = s.toCharArray();
		boolean[] isvisited = new boolean[s.length()];
		int k=0;
		char max=' ';
				for(int i = 0; i<arraychar.length; i++) {
				if(isvisited[i]==false) {	
					int count =1;
					
				for (int j =i+1; j< isvisited.length; j++) {
						
				if (arraychar[i]==arraychar[j]) {
					isvisited[j]=true;					
					count++;				
				}
			}		
				if(count++>k) {
					k=count++;
				max=arraychar[i];	
				}
		}				
		}
				System.out.println("The maximum reapeted CHAR is: "+max+" & is repeated: "+k+" times");		
	}
}
