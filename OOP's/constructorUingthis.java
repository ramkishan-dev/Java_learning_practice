class Student {
    int id; //isntance variable

    Student(int id) { // constructor is a local parameter
        this.id = id; //refers to the current object's variable
        //id: refers to the consturctor parameter..
    }
}

public class constructorUingthis {
    public static void main(String[] args) {
        Student s = new Student(1011);
        System.out.print(s.id);
    }

}
