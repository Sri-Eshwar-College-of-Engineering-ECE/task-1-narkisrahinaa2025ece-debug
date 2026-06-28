public class Employee1 {
    private int employeeId;
    private String name;
    private double salary;
    private static int employeeCount = 0;

    public Employee1(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        employeeCount++;
    }

    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void displayEmployeeCount() {
        System.out.println("Total Employees: " + employeeCount);
    }

    public static void main(String[] args) {
        Employee1 emp1 = new Employee1(101, "Alice", 50000.0);
        Employee1 emp2 = new Employee1(102, "Bob", 60000.0);
        Employee1 emp3 = new Employee1(103, "Charlie", 55000.0);

        emp1.displayEmployee();
        emp2.displayEmployee();
        emp3.displayEmployee();

        Employee1.displayEmployeeCount();
    }
}
