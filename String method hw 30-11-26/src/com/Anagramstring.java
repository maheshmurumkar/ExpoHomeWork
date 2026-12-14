package com;

public class Anagramstring {
static String s="silent";
static String t="listen";

	public static void main(String[] args) {
		char[] as =s.toCharArray();
		char[] at =t.toCharArray();
	
		
		if (as.length!=at.length ) {
			return;}
		
			for(int i=0;i<as.length;i++) {
				boolean fff=false;
				
				for(int j=0;j<at.length;j++) {
					if(as[i]==at[j]) {
						at[j] = '0';
						fff=true;
					}
				}
				if(!fff){
					System.out.println("given string is not anagram");
					return;
				}	
				}
			System.out.println("given string is anagram");
		} 
}

