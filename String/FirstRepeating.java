import java.util.HashSet;

public class FirstRepeating {
    public static void main(String[] args) {
        String str = "Programmming";
        boolean found = false;
        HashSet<Character> set = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (set.contains(ch)) {
                System.out.print("First Reapiting: " + ch);
                found = true;
                break;
            }
            set.add(ch);
        }
        if (!found) {
            System.out.print("Not Repeating");
        }
    }
}