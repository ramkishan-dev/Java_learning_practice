import java.util.*;

public class printName {

    public static void main(String[] srgs) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Etner the String: ");
        String st = ab.nextLine();

        // pirnt the all character one by one
        for (int i = 0; i < st.length(); i++) {
            System.out.println(st.charAt(i));
        }

        ab.close();

    }
}