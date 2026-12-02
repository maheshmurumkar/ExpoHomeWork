package com;

public class Countvovelandconsonant {

	public static void main(String[] args) {
		String s="aencjndiwoxbxuubvxrs";
		char[] c=s.toCharArray();
		int vovel=0;
		int consonant=0;
		for(char cc:c) {
			if(cc=='a' || cc=='e' || cc=='i' || cc=='o' || cc=='u') {
				vovel++;
			}else {
				consonant++;
			}
			
		}
		System.out.println("vovels num : "+vovel+" and consonant num: "+consonant);
	}

}
