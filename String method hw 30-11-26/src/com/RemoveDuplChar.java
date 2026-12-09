package com;

public class RemoveDuplChar {

	public static void main(String[] args) {
		String s = "aaaaaaaAAAUUUHHHHKKihhhhiwwwwwxxxhihwaaaabbbbbb";
		char[] arraychar = s.toCharArray();
		boolean[] isvisited = new boolean[s.length()];
		String news="";
				for(int i = 0; i<arraychar.length; i++) {
				if(isvisited[i]==false) {	
				news=news+arraychar[i];
					
				for (int j =i+1; j< isvisited.length; j++) {
						
				if (arraychar[i]==arraychar[j]) {
				
					isvisited[j]=true;					
									
				}
			}		
				
		}				
		}
				System.out.println(news);		
	}
}
