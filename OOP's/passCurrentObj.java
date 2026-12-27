//Pss Current Boject as a Counsturctor Argument

class Student {
    Student() {
        Teacher t1 = new Teacher(this);
    }
}

class Teacher {
    Teacher(Student s) {
        System.out.println("Student object received..");

    }
}

public class passCurrentObj {
    public static void main(String[] args) {

        Student s = new Student();

    }
}
