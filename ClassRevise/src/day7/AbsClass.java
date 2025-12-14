package day7;

public class AbsClass extends AbsClass1{


	@Override
	public void empDetail() {
		System.out.println("Enter the Employee Details: ");
	}
	
	public static void main(String[] args) {
		AbsClass ab=new AbsClass();
		ab.empDetail();
		ab.empDetails();
	}

}
