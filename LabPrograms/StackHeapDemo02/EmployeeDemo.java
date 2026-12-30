package LabPrograms.StackHeapDemo02;
class Employee {

    int id;
    String name;
    double Salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.Salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + Salary);
        System.out.println("-----------------");

    }
}

public class EmployeeDemo {

    static void main(String[] args) {

        Employee e1 = new Employee(1,"Tony",457000);
        Employee e2 = new Employee(2,"Steve",23000);
        Employee e3 = new Employee(3,"Clint",420000);

        e1.display();
        e2.display();
        e3.display();
    }
}
