package Employee_Management_System;

public class EmployeeApplication {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        service.addEmployee(new Employee(101, "Monii", "Developer", 50000));
        service.addEmployee(new Employee(102, "Rahul", "Tester", 35000));
        service.addEmployee(new Employee(103, "Priya", "Manager", 75000));

        System.out.println("All Employees");

        service.traverseEmployees();

        System.out.println();

        System.out.println("Searching Employee");

        System.out.println(service.searchEmployee(102));

        System.out.println();

        service.deleteEmployee(102);

        System.out.println();

        System.out.println("After Deletion");

        service.traverseEmployees();

    }

}