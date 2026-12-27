class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee Name: " + this.name);
        System.out.println("Employee Salary: " + this.salary);
    }
}

public class usingthis {
    public static void main(String[] args) {
        Employee em = new Employee("Rajat", 15000);

        em.display();

    }

}
