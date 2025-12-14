package day5;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Employee Age: ");
		
		byte age=sc.nextByte();
		System.out.println("Employee Age is: "+age);
		
		System.out.println("Enter the ID No: ");
		
		short id=sc.nextShort();
		System.out.println("Employee ID No : "+id);
		
		System.out.println("Enter the Employee PF.no:");
		
		int pfNo=sc.nextInt();
		System.out.println("Employee PF.no: "+pfNo);
		
		System.out.println("Enter the Employee M.No: ");
		
		long mNo=sc.nextLong();
		System.out.println("Employee M.No: "+mNo);
		
		System.out.println("Enter the Employee Salary:");
		
		float sal=sc.nextFloat();
		System.out.println("Employee Salary: "+sal);
		
		System.out.println("Enter the System Address of Employee: ");
		
		double ad=sc.nextDouble();
		System.out.println("Employee System Address: "+ad);
		
		System.out.println("Enter the Status of Employee:");
		
		boolean status=sc.nextBoolean();
		System.out.println("Employee Status: "+status);
		
		System.out.println("Enter the Name of Employee:");
		
		String n=sc.next();
		System.out.println("Employee Name: "+n);
		
		sc.close();
		
	}

}
