package day13;

import java.util.ArrayList;
import java.util.List;

public class ListClass {

	public static void main(String[] args) {
		
			
//// 		Creating List

			List li=new ArrayList();
		    li.add(10);
		    li.add(20);
		    li.add(30);
		    li.add(40);
		    li.add(50);
		    System.out.println("Created List: "+li);
		
////		Adding Multiple Data Type Values in List
		    
		    li.add(10);
		    li.add("Jeni");
		    li.add('A');
		    li.add(145.7f);
		    li.add(1562738l);
		    System.out.println();
		    System.out.println("Created List with Different Data Type Values: "+li);
		
////		Created List using Wrapper Class		
		
		    List<Integer> wc=new ArrayList<Integer>();
			wc.add(100);
		    wc.add(200);
		    wc.add(400);
		    wc.add(600);
		    wc.add(300);
		    wc.add(500);
		    
////		Finding the Size of List		    
		    
		    System.out.println();
		    int s= wc.size();
		    System.out.println("Size of List: "+s);

////		Adding the Values to the Particular Index
		    
		    System.out.println();
		    wc.add(4, 700);
		    System.out.println("Value added in Index 4: "+wc);

////		Removing the Value in Particular Index		    
		
		    System.out.println();
		    wc.remove(3);
		    System.out.println("Removing the Value of Index 3: "+wc);
		
////		Replacing the Value of Particular Index 		
		
		    System.out.println();
		    wc.set(1, 900);
		    System.out.println("Replacing the Value of Index 1: "+wc);
		    
////		Checking the Value Present in the List or Not		    
		    
		    System.out.println();
		    boolean b= wc.contains(200);
		    System.out.println("Value is Present in List: "+b);
		    
//// 		Finding the Index Position of the Value in List		    
		    
		    System.out.println();
		    int io=wc.indexOf(400);
		    System.out.println("Index Postion of Value 400: "+io);
		    
//// 		Finding the Value of List from Index		    
		    
		    System.out.println();
		    int ig=wc.get(0);
		    System.out.println("Value of List for Index 0: "+ig);

////		Finding the Value of List from Index using For Loop		    
		    
		    System.out.println();
		    System.out.println("Value of List from Index using For Loop:");
		    
		    for(int i=0;i<wc.size();i++) {
		    	System.out.println(wc.get(i));
		    }
		       
////		Finding the Value of List from Index using Enhanced For Loop		    
		    
		    System.out.println();
		    System.out.println("Value of List from Index using Enhanced For Loop:");
		    
		    for(int x:wc) {
		    	System.out.println(x);
		    }
		    
////		Checking whether the List is Empty or Not		    
		    
		    System.out.println();
		    boolean ie= wc.isEmpty();
		    System.out.println("Checking List is Empty: "+ie);
		    
////		Creating New Empty List		    
		    
		    System.out.println();
		    List<Integer> we=new ArrayList<Integer>();
		    System.out.println("Empty List: "+we);
		    we.add(100);
		    we.add(200);
		    we.add(300);
		    we.add(600);
		    we.add(300);
		    we.add(200);

////		Copying Values from Another List
		    
		    System.out.println();
		    we.addAll(wc);	
		    System.out.println("Copied Values from Another List: "+we);
		    
////		Finding the Common Values from the Both List    
		
		    System.out.println();
		    we.retainAll(wc);
		    System.out.println("Common Values of Both List: "+we);	
		    
////		Removing the Values from the List		    
		    
		    System.out.println();
		    we.removeAll(wc);
		    System.out.println("Removing the Common Values in the List: "+we);
		    
    
	}

}
