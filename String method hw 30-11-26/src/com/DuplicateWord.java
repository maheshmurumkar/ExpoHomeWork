package com;

public class DuplicateWord {

	public static void main(String[] args) {
		String s ="my name may my is mahesh is mahesh aa cc dd";
        String[] arrayofst = s.split(" ");
        boolean[] isvisited = new boolean[arrayofst.length];
       
        
        for (int i=0; i<arrayofst.length; i++ ) {	
        	if (isvisited[i]==false) {
        		 int count = 1;
        		
        		for(int j=i+1;j<isvisited.length;j++) {
        			if(arrayofst[i].equals(arrayofst[j])) {
        				isvisited[j]=true;
        				count++;
        			}
        		}
				if(count>0) {
				System.out.println("The word: "+arrayofst[i]+" is repeated: "+count+" times");	
			
				} 
         }
       	}        
	}
}
