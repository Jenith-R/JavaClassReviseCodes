package day13;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetClass {

	public static void main(String[] args) {
		
////	Creating HashSet List(This Set Values will be Printed on Random Basis)
		
		Set<Integer> sh=new HashSet<Integer>();
		
		sh.add(100);
	    sh.add(200);
	    sh.add(300);
	    sh.add(600);
	    sh.add(300);
	    sh.add(200);
	    System.out.println("Creating the HashSet List: "+sh);
	    
////	Creating LinkedHashSet List	(This Set Values will be Printed on Inserted Order )
		
	    System.out.println();
		Set<Integer> slh=new LinkedHashSet<Integer>();
		slh.add(100);
	    slh.add(200);
	    slh.add(300);
	    slh.add(600);
	    slh.add(300);
	    slh.add(200);
	    System.out.println("Creating the LinkedHashSet: "+slh);

////	Creating TreeHashSet List(This Set Value will be Printed on Ascending Order)
		
	    System.out.println();
		Set<Integer> sth=new TreeSet<Integer>();
		sth.add(100);
	    sth.add(200);
	    sth.add(300);
	    sth.add(600);
	    sth.add(300);
	    sth.add(200);
		System.out.println("Creating the TreeHashSet List: "+sth);
		
////	Removing the Value in Set List

		System.out.println();
		sh.remove(200);
		System.out.println("Removing the Value of HashSet List 200:"+sh);
		
////	Printing the Value of HashList Set using Enhanced For Loop
		
		System.out.println();
		for(int x:sh) {
			System.out.println(x);
		}
		
////	Creating the Character List		
		
		System.out.println();
		Set<Character> sc=new TreeSet<Character>();
		sc.add('a');
		sc.add('A');
		sc.add('9');
		sc.add('&');
		sc.add(' ');
		
	// Character List will be Printed in Ascending using ASCII Table 
		
		System.out.println("Created the Character List using TreeSet: "+sc);
		
	}

}
