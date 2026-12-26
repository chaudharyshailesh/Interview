package test.com;

final class Emp {
	
	private final String empName;
	private final int id;
	private final Address addres;
	
	public Emp(String empName, int id, Address addres) {
		super();
		this.empName = empName;
		this.id = id;
		this.addres = addres;
	}

	public String getEmpName() {
		return empName;
	}

	public int getId() {
		return id;
	}

	public Address getAddres() {
		return addres;
	}
		
}
