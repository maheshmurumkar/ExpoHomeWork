package com;

public class Counteverythingchardigitspchar {

	static String s= "AZZHDGSaxn1215156da$1300@@%$#^%#jhka kadj";
	
	
	public static void main(String[] args) {
	System.out.println("lenght of string is: "+s.length());
	
	int charcount= s.replaceAll("[^A-Za-z]", "").length();
	System.out.println("All Alphabet count is: "+charcount);
	

	int uppercharcount=s.replaceAll("[^A-Z]", "").length();
	System.out.println("only UPPERCASEchar count is: "+uppercharcount);

	int lowercharcount=s.replaceAll("[^a-z]", "").length();
	System.out.println("only lowerCASEchar count is: "+lowercharcount);
	
	int digitcount=s.replaceAll("[^0-9]", "").length();
	System.out.println("only digit count is: "+digitcount);
	
	int spcharcount=s.replaceAll("[a-zA-Z0-9]", "").length();
	System.out.println("only Special char count is: "+spcharcount);
	
	}
}