package com;

public class Firstreaptingchar {

	public static void main(String[] args) {
		String s = "aaaaaaaAUHKihiwxhihwaaabbbbbbbbbb";
		char[] arraychar = s.toCharArray();
		boolean[] isvisited = new boolean[s.length()];
		
		
				for(int i = 0; i<arraychar.length; i++) {
				if(isvisited[i]==false) {	
					int count =0;
					
				for (int j =i+1; j< isvisited.length; j++) {
						
				if (arraychar[i]==arraychar[j]) {
					isvisited[j]=true;
					count++;
				}
			}
				if(count>0) {
				System.out.println("The CHAR: "+arraychar[i]+" is repeated: "+(count+1)+" times");
				break;
			}
		}
		
		}

	}

}
