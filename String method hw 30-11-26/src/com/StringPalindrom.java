package com;

public class StringPalindrom {

	static String s="AABBAABBAA";
	public static void main(String[] args) {
		String rev="";
	for(int i=s.length()-1;i>=0;i--) {
		rev=rev+s.charAt(i);
	}
	if(s.equals(rev)) {
		System.out.println("given string is palindrom");
	}else {
		System.out.println("not palindrom");
	}

	}

}
