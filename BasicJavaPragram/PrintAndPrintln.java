package com.BasicJavaPragram;

public class PrintAndPrintln {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		
		String input = "This is Java program";
		
		String noSpaces = input.replace(" ","");
		
		String Reversed = new StringBuilder(noSpaces).reverse().toString();
		
		System.out.println("Original String: " + input);
		System.out.println("noSpace String: "  + noSpaces);
		System.out.println("Reversed String: " + Reversed);


	}

}
