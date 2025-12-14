package day26;

public class ConstructorClass extends ParentConstructor{
	
////		Creating Default Constructor / Non Parameterized Constructor

		public ConstructorClass() {
			
//		Using This Keyword matches the parameter
			
			super("Jenith",988763572l);
			System.out.println("Default Constructor / Non Parameterized Constructor");
		}
		
		public ConstructorClass(int id) {
			
//		Control Shifts here
		
			System.out.println("Parameterized Constructor");
			System.out.println(id);
		}
	
		public ConstructorClass(String name,long phone) {
			
			System.out.println("String Long Constructor");
			System.out.println(name);
			System.out.println(phone);
		}
	
	
	
	public static void main(String[] args) {
		
//	 Creating Object
		
		ConstructorClass sc=new ConstructorClass();
		

	}

}
