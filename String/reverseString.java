import java.util.*;

public class reverseString {

    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Enter the String ");
        String str = ab.nextLine();
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        System.out.print(rev);

        ab.close();

    }
}
