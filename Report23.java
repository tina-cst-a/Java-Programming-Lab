class Student {
    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + id);
    }
}

public class StudentMain {
    public static void main(String[] args) {
        Student s1 = new Student("Rahim Ahmed", 101);
        s1.display();
    }
}
