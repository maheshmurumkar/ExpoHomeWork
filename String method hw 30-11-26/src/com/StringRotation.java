package com;

public class StringRotation {

	public static void main(String[] args) {
		String s1 = "abcd";
		String s2 = "bcda";
		
		String s3=s1+s1;
		
		if(s1.length()!=s2.length()) {
			System.out.println("not rotation");
		}else
		 if (s3.contains(s2)) {
			System.out.println("String s1 is rotation of string s2");
			
		}else {
			System.out.println("not rotation");
		}
	}

}
