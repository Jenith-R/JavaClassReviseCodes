package day25;

import java.util.ArrayList;
import java.util.List;

public class ExceptionClass {

	public static void main(String[] args) {

////		Arithmetic Exception
		
		System.out.println(0);
		System.out.println(1);
		try {
		System.out.println(2/0);
		}
		catch(ArithmeticException e){
			System.out.println("Don't divisible");
		}
		finally {
			System.out.println("Success");
		}
		
		System.out.println(3);
		System.out.println(4);
		System.out.println(5);
		
////		Null Pointer Exception		
		
		String s=null;
		System.out.println(s.charAt(2));
		
////		String IndexOutOfBound Exception		
		
		String s1="Hi";
		System.out.println(s1.charAt(5));
		
///		ArrayOutOfBound Exception		
		
		int a[]=new int[3];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;

////		IndexOutOfBound Exception
		
		List<Integer> li=new ArrayList<Integer>();
		li.add(10);
		li.add(20);
		li.add(30);
		
		System.out.println(li.get(4));

////		NumberFormat Exception
		
		String price="$67899";
		
		int int1 = Integer.parseInt(price);
		
		if(int1>=50000) {
			
			System.out.println("Product is Greater that 50k");
		}

		
	}

}
