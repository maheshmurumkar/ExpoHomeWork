package com;

public class Replacestring {

	public static void main(String[] args) {
		String s="mahesh";
		String t="omkar";
		System.out.println("name of s is: "+s);
		System.out.println("name of t is: "+t);
		
		s=s+t;
		
		t=s.substring(0,s.length()-t.length());
		
		s=s.substring(t.length());
		
		System.out.println("name of s is: "+s);
		System.out.println("name of t is: "+t);
		
	}

}
