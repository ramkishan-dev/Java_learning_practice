
//convert String Lover to Upper case...
import java.util.*;

public class LowerToUpper {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Enter the Stirng: ");
        String str = ab.nextLine();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);

            }
            result.append(ch);
        }
        System.out.print(result);

        ab.close();
    }

}
