package day10;

public class SampleStringMethods {

	public static void main(String[] args) {
		
String s="Welcome to my Program";
		
////	Finding the Length of String 		
		
		int l=s.length();
		System.out.println("Length of String is: "+l);
		
////	Changing the String to UpperCase
		
		String uc=s.toUpperCase();
		System.out.println("UpperCase of Given String is: "+uc);
		
////	Changing the String to LowerCase	
	
		String lc=s.toLowerCase();
		System.out.println("LowerCase of Given String is: "+lc);
	
///		Checking the Sequence of Given String(Prefix)
	
		boolean sc=s.startsWith("Wel");
		System.out.println("Given String is Starts with Wel: "+sc);
				
////	Checking the Sequence of Given String(Suffix)

		boolean ssc=s.endsWith("ram");
		System.out.println("Given String is Ends with ram: "+ssc);
		
///		Finding the Sequence of given String is same or not

		boolean ss=s.contains("my");
		System.out.println("Given String contains 'my': "+ss);
		
//// 	Changing the Letter in Given String
	
		String r=s.replaceAll("to","");
		System.out.println("Changing the Letter of Given String: "+r);
		
///		Finding the Index Position of String		

		int i=s.indexOf("e");
		int is=s.indexOf("e", i+1);
		int in=s.lastIndexOf("e");
		System.out.println("Index Position of String: "+i);
		System.out.println("Next Index of String 'e': "+is);
		System.out.println("Last Index Position of String: "+in);
		
////	Getting the Character of the Given String using index

		char cg=s.charAt(3);
		System.out.println("Chartacter of the Given Index is: "+cg);
		
//// 	Using For finding the Character of Index		
		
		for(int j=0;j<s.length();j++) {
			char ci=s.charAt(j);
			System.out.println("Getting the Character Index of String:"+ci);
		}
		
	}

}
