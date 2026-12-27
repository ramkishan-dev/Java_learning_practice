class Student {
    Student() {
        this(1002);
        System.out.println("Default Constructor");
    }

    Student(int id) {
        System.out.println("ID: " + id);
    }
}

public class thisCallAnotherConstructor {
    public static void main(String[] args) {
        Student s = new Student();

    }

}
