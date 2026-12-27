import java.util.Scanner;

public class countString {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String str = ab.nextLine();
        int totalChar = 0;
        int CharWithoutSpace = 0;
        int space = 0;
        int word = 0;

        boolean inword = false;
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            totalChar++;

            if (Character.isWhitespace(ch)) {
                space++;
                inword = false;
            } else {
                CharWithoutSpace++;

                if (!inword) {
                    word++;
                    inword = true;
                }
            }
        }
        System.out.println("Total Character: " + totalChar);
        System.out.println("Without Sapce Character: " + CharWithoutSpace);
        System.out.println("Coutn Space: " + space);
        System.out.print("Coutn words: " + word);

        ab.close();

    }

}
