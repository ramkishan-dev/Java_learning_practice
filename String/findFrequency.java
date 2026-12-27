import java.util.HashMap;

public class findFrequency {
    public static void main(String[] args) {
        String str = "Programming";
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (map.containsKey(ch)) { //Check key exists
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        for (char ch : map.keySet()) {
            System.out.println(ch + " = " + map.get(ch));
        }

    }
}