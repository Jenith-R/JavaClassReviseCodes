package day7;

public class FullAbsDemo implements FullAbs {

	@Override
	public void empComp() {
		System.out.println("Enter the Company Details: ");
	}
	@Override
	public void empCompId() {
		System.out.println("Enter the Company Code: ");
	}
	@Override
	public void empCompExp() {
		System.out.println("Enter the Company Expenes: ");
	}
	public static void main(String[] args) {
		FullAbsDemo fd=new FullAbsDemo();
		fd.empComp();
		fd.empCompId();
		fd.empCompExp();
	}
	

}
