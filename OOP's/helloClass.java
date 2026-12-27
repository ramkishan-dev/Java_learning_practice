//Class: - A class is a blueprint or template used to create objects.....

class Student {
    String name;
    int age;
    int rollNo;

    // Methods..
    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.print(rollNo);
    }
}

public class helloClass {
    public static void main(String[] args) {
        // calssName objectName= new ClassName(); //created object
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "kishan";
        s1.age = 23;
        s1.rollNo = 1011;

        s2.name = "Rajat";
        s2.age = 22;
        s2.rollNo = 1141;

        s1.display();
        s2.display();
    }
}