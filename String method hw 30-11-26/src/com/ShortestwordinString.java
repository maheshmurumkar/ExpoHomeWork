package com;

public class ShortestwordinString {

	public static void main(String[] args) {
	String s ="alnchk shck knsclkn scnk sds ksnln";
    String[] arrayofst =s.split(" ");
    int length=s.length();
    String min="";
    
    for(int i=0; i<arrayofst.length; i++) {
    	int wordl=arrayofst[i].length();
    	
    	if(wordl<length) {
    		min=arrayofst[i];
    		length=wordl;
    	}
    	
    }
    System.out.println("the shortest word is: "+min+" it have "+length+ " character");
	}

}
