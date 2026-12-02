package com;

public class ASCIIvalue {

	public static void main(String[] args) {
		String name = "  My Name is Mahesh Dinkar";
		
		for(int i=0;i<name.length();i++) {
			char ch = name.charAt(i);
			int ascii =(int) ch;
			System.out.println("ASCII value of: "+ch+" is: "+ascii);
		}

	}

}
