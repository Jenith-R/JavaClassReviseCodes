package day27;

public class EncapsulationClass {
	
	private int id;
	private String name;
	private long phone;

////		To get Getters and Setter Right Click and Click Generate Getters and Setters

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public long getPhone() {
		return phone;
	}
	
	public void setPhone(long phone) {
		this.phone = phone;
	}

	public static void main(String[] args) {
		
		EncapsulationClass ec=new EncapsulationClass();
		
		ec.setId(18);
		ec.setName("Jenith");
		ec.setPhone(987674862l);
		
		System.out.println(ec.getId());
		System.out.println(ec.getName());
		System.out.println(ec.getPhone());
		
		
	}

}
