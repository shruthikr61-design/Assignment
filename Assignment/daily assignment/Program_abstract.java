

//Abstract parent class
abstract class Employee {

 int employeeId;
 String employeeName;

 // Parameterized constructor
 Employee(int employeeId, String employeeName) {
     this.employeeId = employeeId;
     this.employeeName = employeeName;
 }

 // Abstract method
 abstract double calculateSalary();

 // Concrete method
 void displayDetails() {
     System.out.println("Employee ID: " + employeeId);
     System.out.println("Employee Name: " + employeeName);
 }
}

//FullTimeEmployee child class
class FullTimeEmployee extends Employee {

 double monthlySalary;

 FullTimeEmployee(int employeeId, String employeeName,
                  double monthlySalary) {
     super(employeeId, employeeName);
     this.monthlySalary = monthlySalary;
 }

 // Override calculateSalary()
 @Override
 double calculateSalary() {
     return monthlySalary;
 }

 // Override displayDetails()
 @Override
 void displayDetails() {
     super.displayDetails();
     System.out.println("Employee Type: Full Time");
     System.out.println("Monthly Salary: Rs." + calculateSalary());
 }
}

//PartTimeEmployee child class
class PartTimeEmployee extends Employee {

 int hoursWorked;
 double hourlyRate;

 PartTimeEmployee(int employeeId, String employeeName,
                  int hoursWorked, double hourlyRate) {
     super(employeeId, employeeName);
     this.hoursWorked = hoursWorked;
     this.hourlyRate = hourlyRate;
 }

 // Override calculateSalary()
 @Override
 double calculateSalary() {
     return hoursWorked * hourlyRate;
 }

 // Override displayDetails()
 @Override
 void displayDetails() {
     super.displayDetails();
     System.out.println("Employee Type: Part Time");
     System.out.println("Hours Worked: " + hoursWorked);
     System.out.println("Hourly Rate: Rs." + hourlyRate);
     System.out.println("Calculated Salary: Rs." + calculateSalary());
 }
}

//Main class
public class Program_abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

     // Create FullTimeEmployee object
     FullTimeEmployee emp1 =
         new FullTimeEmployee(101, "Rahul", 50000);

     // Create PartTimeEmployee object
     PartTimeEmployee emp2 =
         new PartTimeEmployee(102, "Amit", 80, 300);

     // Display Full Time Employee details
     System.out.println("Full Time Employee Details:");
     emp1.displayDetails();

     // Display Part Time Employee details
     System.out.println("\nPart Time Employee Details:");
     emp2.displayDetails();
 }




	}