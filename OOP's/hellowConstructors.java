/*Constructors:- A constructor is a special member of a class that is used to initialize an object... 
*. - Whenever we create an object useing the new keyword, its constructor is colled... */
//Class
class Student{
    String name;
    int age;
    float marks;

    //Constructor
    Student(){
        name="Kishan";
        age=23;
        marks=95;
    }
    //Constructors...
    void  display(){
        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Marks: "+ marks);
    }
}
public class hellowConstructors {

    public static void main(String[] args){
        Student s1=new Student();

        s1.display();
    }
}