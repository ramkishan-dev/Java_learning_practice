//No-Argument Constructor

class Student {
    String name;
    float marks;

    Student() {
        name = "kishan";
        marks = 88;
    }

    void display() {
        System.out.println(name);
        System.out.println(marks);

    }
}

public class NoArgumentConstructor {

    public static void main(String[] args) {
        Student s = new Student();

        s.display();
    }
}