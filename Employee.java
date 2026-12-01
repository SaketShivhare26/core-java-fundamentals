
public class Employee {
    int employeeId;
    String name;
    double salary;
    String department;
    
    Employee(int employeeId, String name, double salary, String department)
    {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.department = department;
        
    }
     void displayDetails(){
            System.out.println(employeeId);
            System.out.println(name);
            System.out.println(salary);
            System.out.println(department);
            System.out.println("---------------");
        }


// Main Method
public static void main(String[] args)
{
    // Object Creation
    Employee emp1 = new Employee(101, "Saket", 45000.00, "Zoho");
    Employee emp2 = new Employee(102, "Shivani", 500000.00, "Zoho");
    emp1.displayDetails();
    emp2.displayDetails();
}

}