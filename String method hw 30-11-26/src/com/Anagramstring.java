package com;

public class Anagramstring {
static String s="silentk";
static String t="listeno";

	public static void main(String[] args) {
		char[] as =s.toCharArray();
		char[] at =t.toCharArray();
		boolean flag=false;
		if (as.length==at.length ) {
			
			for(int i=0;i<as.length;i++) {
				
				for(int j=0;j<at.length;j++) {
					if(as[i]==at[j]&&as[i]!=at[j]) {
						flag = true;
					}
					
				}
			}
		}
		if(flag) {
			System.out.println("given string is anagram");
		}else {
			System.out.println("given string is not anagram");
		}
	}

}