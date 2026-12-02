package com;

public class Removewhitespace {

	public static void main(String[] args) {
		String name = "  My Name is Mahesh Dinkar";
        String text = name.replaceAll(" ","");
        System.out.println(text);
	}

}
