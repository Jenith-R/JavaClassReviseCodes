package day26;

public class ParentConstructor {

	public ParentConstructor(){
		
		System.out.println("Parent Constructor");
		
	}
	
	public ParentConstructor(String name,long phone) {
		
		System.out.println("Parent Paramterized Constructor");
		System.out.println(name);
		System.out.println(phone);
	}
	
	
}
//// 	This Keyword used to call the current class constructor
////		Super Keyword used to call the Parent class constructor