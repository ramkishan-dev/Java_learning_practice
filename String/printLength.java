
//coutnt Stirng /find the length()..
import java.util.*;

public class printLength {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Etner the String:");
        String str = ab.nextLine();

        int count = 0;
        for (char ch : str.toCharArray()) {
            count++;
            System.out.print(ch + " ");
        }

        System.out.print("\nCount is: " + count);

        ab.close();

    }
}