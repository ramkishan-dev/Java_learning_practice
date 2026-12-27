/*Constructor Overloading :- Defining multiple constructors in the
 same class with different parameter lists...*/

class Student {
    String name;
    int age;

    //constructor
    Student() {
        name = "unknown";
        age = 0;
    }

    Student(String n) {
        name = n;
        age = 0;
    }

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.print("\nName: " + name + "\n Age: " + age);
    }
}

public class CconstructorOverloading {
    public static void main(String[] args) {
        Student s = new Student();
        Student s1 = new Student("kishan");
        Student s2 = new Student("Balvant", 21);

        s.display();
        s1.display();
        s2.display();
    }
}