
public class basicProgram {
    public static void main(String[] args) {
        String s1 = "Ja" + "va";
        String s2 = "Java";

        System.out.println(s1 == s2);
        String s3 = "Hello"; // String pool--> "Hello", "World"
        String s4 = s3 + "World"; // resolve runtime....Heap
        String s5 = "Hello World";

        System.out.println(s4 == s5);
        String s6 = "Hello";
        String s7 = s6;

        System.out.println(s6 == s7);
        String s8 = "Hello";
        s8 = "World";
        System.out.println(s8);

        String s9 = new String("Hello");
        String s10 = "Hello";

        System.out.println(s9 == s10); // false
    }
}