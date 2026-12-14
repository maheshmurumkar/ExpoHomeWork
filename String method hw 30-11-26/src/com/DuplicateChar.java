package com;

public class DuplicateChar {

	public static void main(String[] args) {
		String s = "aaaaaaaAUHKihiwxhihwaaabbbbbbbbbb";
		char[] arraychar = s.toCharArray();
		boolean[] isvisited = new boolean[s.length()];
		
		
				for(int i = 0; i<arraychar.length; i++) {
				if(isvisited[i]==false) {	
					int count =1;
					
				for (int j =i+1; j< isvisited.length; j++) {
						
				if (arraychar[i]==arraychar[j]) {
					isvisited[j]=true;
					count++;
				}
			}
				if(count>1) {
				System.out.println("The CHAR: "+arraychar[i]+" is repeated: "+(count)+" times");
				
			}
		}
		
		}

	}

}
