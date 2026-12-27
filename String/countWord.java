import java.util.*;

public class countWord {

    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Etner the Sentance: ");
        String str = ab.nextLine();
        int count = 0;
        boolean isword = false;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!Character.isWhitespace(ch)) {
                if (!isword) {
                    count++;
                    isword = true;
                }
            } else {
                isword = false;
            }
        }
        System.out.print(count);

        ab.close();
    }
}