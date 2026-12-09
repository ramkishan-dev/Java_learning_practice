public class strMethods {
    public static void main(String[] args) {

        String s = new String("Kishan");
        String s1 = new String("     ");
        String s2 = new String("");
        // Lenght
        System.out.println(s.length());
        System.out.println(s.isEmpty()); // false
        System.out.println(s.isBlank());// false

        System.out.println("----------------------------------");
        System.out.println(s1.length());// 5
        System.out.println(s1.isEmpty()); // false
        System.out.println(s1.isBlank());// true

        System.out.println("----------------------------------");
        System.out.println(s2.length());// 0
        System.out.println(s2.isEmpty()); // true
        System.out.println(s2.isBlank());// true

        // Character access........
        String s3 = new String("Kushwaha");
        String s4 = new String("KUSHWAHA");
        System.out.println(s4.charAt(2));

        System.out.println(s3 == s4);// Compare References....(==) //false
        System.out.println(s3.equals(s4)); // compare the valuses... //false
        // char[] arr=s3.toCharArray();
        System.out.println(s3.equalsIgnoreCase(s4)); // ture
        System.out.println(s3.compareTo(s4)); // -ve, 0, +ve.... //32 compare ASCII Valuses...

        // Searching

        String s5 = new String("Ramkishan");
        System.out.println(s5.contains("Ram"));// true
        System.out.println(s5.indexOf('n')); // 8
        System.out.println(s5.strip());
        System.err.println(s5.trim());
        System.err.println(s5.repeat(4));
        System.out.println(s5.replace('R', 'K'));
        String s6 = "Hello-Kishan-Bhai";
        String[] arr2 = s6.split("-");
        for (String st : arr2) {
            System.out.print(st);
        }
        System.out.println();
        System.out.println(String.join("-", "a", "b", "c"));

        // Conversion
        String st1 = new String(String.valueOf(10));
        System.out.print(st1);

        byte[] arr3 = s5.getBytes();
        for (byte i : arr3) {
            System.out.print(i + " , ");
        }

        // intern(), format(),...
        String st3 = new String("Bahi");
        String st4 = st3.intern();
        System.out.println(st3 == st4); // false

        String name = "Kishan";
        int age = 23;
        System.out.println("Hello " + name + ", your age is " + age);
        System.out.println(String.format("Hello %s, your age is %s", name, age));

    }
}