package day6;

public class PolyClass {

	//Passing Arguments in Method
	
	public void empDetail(String name) {
		System.out.println("Employee Name :"+name);
	}

	//Data Type Count
	
	public void empDetail(String name,int id) {
		System.out.println("Employee Name :"+name);
		System.out.println("Employee Name :"+id);
	}
	
	// Data Type
	public void empDetail(int age) {
		System.out.println("Employee age :"+age);
	}
	
	public void empDetail(boolean status) {
		System.out.println("Employee status :"+status);
	}
	
	// Data Type Order
	
	public void empDetail(String name,float sal) {
		System.out.println("Employee Name :"+name);
		System.out.println("Employee Salary :"+sal);
		
	}
	
	public void empDetail(float sal,String name) {
	
		System.out.println("Employee Salary :"+sal);
		System.out.println("Employee Name :"+name);	
	}
	
	public static void main(String[] args) {
	
		PolyClass E=new PolyClass();
		E.empDetail("Jenith");
		E.empDetail("Jenith",12);
		E.empDetail(25);
		E.empDetail(true);
		E.empDetail("Jenith", 17528.35f);
		E.empDetail(17522.67f, "Jenith");
	}

}
