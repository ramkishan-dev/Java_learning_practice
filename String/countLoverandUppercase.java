import java.util.Scanner;

public class countLoverandUppercase {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Enter the new Stirng: ");
        String str = ab.nextLine();

        int Lover = 0;
        int upper = 0;

        StringBuffer LoverC = new StringBuffer();
        StringBuffer UpperC = new StringBuffer();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                Lover++;
                LoverC.append(ch);
            } else {
                upper++;
                UpperC.append(ch);
            }
        }
        System.out.println("String is: " + str);
        System.out.println("Upper count: " + UpperC + ": " + upper);
        System.out.println("Lover count: " + LoverC + ": " + Lover);

        ab.close();

    }

}
