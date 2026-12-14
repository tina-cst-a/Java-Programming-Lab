public class CompanyDemo {
    public static void main(String[] args) {
        Manager m = new Manager("Karim Hasan", 55000, "IT");
        Developer d = new Developer("Sadia Islam", 45000, "Java");

        m.manage();
        System.out.println();
        d.code();
    }
}

class BaseEmployee {
    String name;
    double salary;

    BaseEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void showInfo() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }
}

class Manager extends BaseEmployee {
    String department;

    Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    void manage() {
        showInfo();
        System.out.println("Role: Manager, Department: " + department);
    }
}

class Developer extends BaseEmployee {
    String language;

    Developer(String name, double salary, String language) {
        super(name, salary);
        this.language = language;
    }

    void code() {
        showInfo();
        System.out.println("Role: Developer, Language: " + language);
    }
}
