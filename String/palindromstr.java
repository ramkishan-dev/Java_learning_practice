import java.util.*;

public class palindromstr {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String str = ab.nextLine();

        int left = 0;
        int right = str.length() - 1;
        boolean isPalindrom = true;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                isPalindrom = false;
                break;

            }
            left++;
            right--;

        }
        if (isPalindrom) {
            System.out.println("Is palindrom..");
        }
        if (!isPalindrom) {
            System.out.print("not Palindrom");
        }
        ab.close();
    }

}
