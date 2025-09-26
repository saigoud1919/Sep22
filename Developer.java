package OOPProgramming;

public class Developer extends Employee {
String programmingLanguage;
public Developer(String name,double Salary,String programmingLanguage) {
	this.name=name;
	this.Salary=Salary;
	this.programmingLanguage=programmingLanguage;
}
	public void displayDetails() {
		System.out.println("Developer Details");
		System.out.println("Name:"+name);
		System.out.println("Salary:"+Salary);
		System.out.println("Programming Language:"+ programmingLanguage);
		}
	
}
