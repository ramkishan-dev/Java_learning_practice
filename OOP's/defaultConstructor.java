/**
 * defaultConstructor
 */
class Student {
    String name;
    int age;
    float marks;
}

public class defaultConstructor {
    public static void main(String[] args) {

        Student s1 = new Student();

        System.out.println(s1.name); // null
        System.out.println(s1.age); // 0
        System.out.println(s1.marks); // 0.0
    }

}