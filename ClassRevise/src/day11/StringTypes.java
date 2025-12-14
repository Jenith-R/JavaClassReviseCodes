package day11;

public class StringTypes {

	public static void main(String[] args) {

////	Literal String(If given String has Duplicates it will store in Same memory)
		
		String s="Welcome";
		String s1="Welcome";
		System.out.println("Literal String/Immutabble String-Same Strings");
		System.out.println(System.identityHashCode(s));
		System.out.println(System.identityHashCode(s1));
		
//// Literal String(Cannot modify the Values in memory)
		
		String ls="Welcome";
		String ls1="Programmers";
		System.out.println();
		System.out.println(System.identityHashCode(ls));
		System.out.println(System.identityHashCode(ls1));
		ls=ls.concat(ls1);
		System.out.println("Concat of Given String:"+ls);
		System.out.println("Values in the Memory Can not be Modified");
		System.out.println(System.identityHashCode(ls));
		System.out.println();
		
		
////	Non Literal String(If given String has Duplicates it will store in different memory)		
		
		String ns=new String("Welcome");
		String ns1=new String("Welcome");
		System.out.println("Non Literal String/Mutable String-Same Strings");
		System.out.println(System.identityHashCode(ns));
		System.out.println(System.identityHashCode(ns1));
		System.out.println();
		
//// 	Non Literal String(Can be modify the Values in memory)
			
			StringBuffer nls=new StringBuffer("Welcome");
			StringBuffer nls1=new StringBuffer("Programmers");
			System.out.println(System.identityHashCode(nls));
			System.out.println(System.identityHashCode(nls1));
			nls=nls.append(nls1);
			System.out.println("Append of Given String:"+nls);
			System.out.println("Values in the Memory Can be Modified");
			System.out.println(System.identityHashCode(nls));		

	}

}
