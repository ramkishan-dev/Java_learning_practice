public class strRepresent{
    public static void main(String[] arag ){
        String str=new String("hello");
        System.out.println(str);

        String str1= new String("Kishan");
        String str2=new String(str1);
        System.out.println(str2);

        String str3="Ram"; //String Pool Object..
        String str4= new String(str3); //Heap Object..
        System.out.println(str3==str4);
    //String  Character.... 
        char[] arr={'K', 'i', 's', 'h', 'a', 'n', ' ',  'B', 'h', 'a', 'i'};
        String str5=new String(arr);
        System.out.println(str5);

        String str6=new String(arr, 0, 6);
        System.out.println(str6);

          //String Byte...
        byte[] arr2={97, 98, 99,100,46,46,46,46, 122, };
        String str7=new String(arr2);
        System.out.println(str7);
        
        byte[] arr3={65, 66, 67,68,46,46,46,46, 90, };
        String str8=new String(arr3);
        System.out.println(str8);

        //StringBuilder....
        StringBuilder sb=new StringBuilder("Hello");
        String str9=new String(sb);
        System.out.println(str9);

         //StringBuffer......
        StringBuffer sbb=new StringBuffer("Hello kishan");
        String str10=new String(sbb);
        System.out.println(str10);

    }
}