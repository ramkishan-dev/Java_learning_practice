//create Calss
class Employe {
    String name;
    int age;
    float Salary;

    // mehtods
    void display() {
        System.out.print("Name: " + name + "\n Age: " + age + "\nSalary: " + Salary);
    }
}

public class practiceClass {
    public static void main(String[] args) {
        Employe Em = new Employe();

        Em.name = "Raman Kumar";
        Em.age = 25;
        Em.Salary = 45500;

        Em.display();
    }

}