package com;

public class Reversecharandword {

	static String s = "my name is mahesh";

	public static void main(String[] args) {
		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		System.out.println("reverse char: "+rev);
		
		String[] arrayst = s.split(" ");
		String revtext = "";
		for(int i = arrayst.length - 1; i >= 0; i--) {
			revtext=revtext+arrayst[i] +" ";
		}
		System.out.println("reverse text: "+revtext);
	}

}
