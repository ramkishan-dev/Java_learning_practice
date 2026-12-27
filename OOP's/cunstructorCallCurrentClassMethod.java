
//this: to call current class methods

class hello{
    void display(){
        System.out.println("Hello! Kishan");
    }
    void  show(){
        this.display();
    }
}
public  class cunstructorCallCurrentClassMethod {

    public  static void  main(String[]args){
        hello s=new hello();
        s.show();
    }
}