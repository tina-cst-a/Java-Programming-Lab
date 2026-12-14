public class EmployeeSalarySystem {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee();
        Employee emp2 = new PartTimeEmployee();

        System.out.println("Full-Time Employee Salary: " + emp1.calculateSalary() + " BDT");
        System.out.println("Part-Time Employee Salary: " + emp2.calculateSalary() + " BDT");
    }
}

class Employee {
    double calculateSalary() {
        return 0;
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary = 30000;

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked = 80;
    double hourlyRate = 250;

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}
