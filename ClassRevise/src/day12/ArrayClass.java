package day12;

public class ArrayClass {

	public static void main(String[] args) {
		int a[]=new int[5];
		a[0]=15;
		a[1]=14;
		a[2]=17;
		a[3]=18;
		a[4]=12;
		
////	Printing the Values of Given Array using particular Array Index		
		
		System.out.println("Printing values of Given Array using Index");
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		System.out.println(a[3]);
		System.out.println(a[4]);
		System.out.println();
		
////		Finding the Length of an Array

		int l = a.length;
		System.out.println("Length of Given array: "+l);
		System.out.println();
		
////	Printing the Given Values of an Array using Normal For Loop

		System.out.println("Printing the Given Values of Array using Normal For Loop");
		for(int i=0;i<a.length;i++) {
			
			System.out.println(a[i]);
		}
		System.out.println();
		
////	Printing the Given Values of an Array using Enhanced For Loop			
		
		System.out.println("Printing the Given Values of Array using Enhanced For Loop");
		for(int x:a) {
			
			System.out.println(x);
		}
		
	}

}
