package OOPProgramming;

public class Test {

	public static void main(String[] args) {
		Employee emp1=new Manager("Sai",50000,"Development");
		emp1.displayDetails();
		Employee emp2=new Developer("Teja",60000,"Java");
		emp2.displayDetails();

	}

}
