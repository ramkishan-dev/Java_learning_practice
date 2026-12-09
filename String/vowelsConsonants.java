import java.util.Scanner;

public class vowelsConsonants {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);

        System.out.print("Etner the String ");
        String str = ab.nextLine();
        int vowels = 0;
        int consonants = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'e' || ch == 'o' || ch == 'u') {
                vowels++;
            } else {
                consonants++;
            }
        }
        System.out.println("Vowels:" + vowels);
        System.out.print("Consonants:" + consonants);

        ab.close();
    }

}
