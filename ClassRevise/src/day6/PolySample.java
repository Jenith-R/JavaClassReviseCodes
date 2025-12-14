package day6;

public class PolySample extends PolyClass2 {
	public void empId() {
		System.out.println("Employee ID differs");
	}
	public static void main(String[] args) {
		PolySample ps=new PolySample();
		ps.empDetails();
		ps.empId();
	}

}

// Method OverRiding

//if we need all data we need to use super keyword
//public class PolySample extends PolyClass2 {
//	public void empId() {
//		super.empId();
//		System.out.println("Employee ID differs");
//	}
//	public static void main(String[] args) {
//		PolySample ps=new PolySample();
//		ps.empDetails();
//		ps.empId();
//	}
//
//}