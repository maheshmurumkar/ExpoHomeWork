package com;

public class Longestwordinstring {
	
	public static void main(String[] args) {
		String s ="my name may my is mahesh is mahesh aa cc dd";
        String[] arrayofst = s.split(" ");
       int k =0 ;
       String max="";
        
        for (int i=0; i<arrayofst.length; i++ ) {	
        	int count=arrayofst[i].length();
        
        	if(count>k) {
        		max=arrayofst[i];
        		k=count;
        	
        	}
         }
        System.out.println("the longest word is: "+max+" it have "+k+ " character");
	  }        
	}


