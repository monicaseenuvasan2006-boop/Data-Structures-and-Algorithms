package Employee_Management_System;

public class EmployeeService {

    Employee[] employees = new Employee[5];

    int size = 0;

    public void addEmployee(Employee employee) {

        if (size < employees.length) {

            employees[size] = employee;
            size++;

            System.out.println("Employee Added Successfully.");

        } else {

            System.out.println("Array is Full.");

        }

    }

    public Employee searchEmployee(int employeeId) {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeId() == employeeId) {
                return employees[i];
            }

        }

        return null;
    }

    public void traverseEmployees() {

        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
        }

    }

    public void deleteEmployee(int employeeId) {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeId() == employeeId) {

                for (int j = i; j < size - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                employees[size - 1] = null;
                size--;

                System.out.println("Employee Deleted Successfully.");
                return;

            }

        }

        System.out.println("Employee Not Found.");

    }

}