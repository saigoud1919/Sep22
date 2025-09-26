package OOPProgramming;

public class Manager extends Employee {
	String department;

	public Manager(String name, double Salary,String department) {
		super();
		this.name=name;
		this.department = department;
		this.Salary=Salary;
	}
	public void displayDetails() {
		System.out.println("Manager Details");
		System.out.println("Name:"+name);
		System.out.println("Salary:"+Salary);
		System.out.println("Department:"+ department);
	}
	
}
