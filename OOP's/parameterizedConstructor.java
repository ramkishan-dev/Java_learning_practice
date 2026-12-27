//Parameterized Constructor

class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;

    }

    void display() {
        System.out.print("\nName: " + name + "\nAge: " + age);
    }
}

public class parameterizedConstructor {
    public static void main(String[] args) {

        Student s = new Student("kishan", 23);
        Student s1 = new Student("Rajat", 25);
        Student s2 = new Student("Rahul", 25);
        Student s3 = new Student("Balvant", 21);

        s.display();
        s1.display();
        s2.display();
        s3.display();
    }

}
