class Employee {
    String name;
    int salary;

    // Parameterized constructor
    Employee(String n, int s) {
        name = n;
        salary = s;
    }

    // Copy constructor (creates safe duplicate)
    Employee(Employee e) {
        name = e.name;
        salary = e.salary;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        // Original object
        Employee emp1 = new Employee("Ali", 50000);

        // Duplicate object using copy constructor
        Employee emp2 = new Employee(emp1);

        // Changing duplicate object data
        emp2.name = "Ahmed";
        emp2.salary = 70000;

        System.out.println("Original Employee:");
        emp1.display();

        System.out.println("Duplicate Employee:");
        emp2.display();
    }
}
