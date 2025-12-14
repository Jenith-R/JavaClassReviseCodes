package day11;

public class SampleStringMethods {

	public static void main(String[] args) {
////	 Finding the Given Strings are Equal
		
		 String s="Welcome";
		 String s1="Programmers";
		 
		 boolean e = s.equals(s1);	
		 System.out.println("Given Strings are Equal or Not: "+e);
		 
////	Finding the Given Strings equal without Case Sensitive
		 
		 boolean ec = s.equalsIgnoreCase(s1);
		 System.out.println("Given Strings are Casesensitive or Not: "+ec);
		 
////	Finding the given String is Empty or Not
		
		boolean empty = s.isEmpty();
		System.out.println("Given String is Empty or Not: "+empty);
		
////	Removing the unwanted Space in given String		
		
		String s2=" Welcome ";
		String t = s2.trim();
		System.out.println("Removing Space using Trim Method: "+t);
		
////	Printing the Specific word from given String using SubString Method(From index,To index)
		
		String p="Welcome to my Program";
		String ps = p.substring(11, 21);
		System.out.println("Printing the Specific Word from the Given String using SubString Method(from index,to index): "+ps);
		
///		Printing the Specific word from given String using SubString Method(Only From index)
		
		String ps1 = p.substring(11);
		System.out.println("Printing the Specific Word from the Given String using SubString Method(only from index): "+ps1);
		
		
	}

}
