package string;

public class StringBasicMain {

    public static void main(String[] args) {

        String str = "hello";
        String str2 = new String("hello");

        System.out.println(str);
        System.out.println(str2);

        System.out.println(str.length());
        System.out.println(str.charAt(0));
        System.out.println(str.indexOf('e'));
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        System.out.println(str.trim());
        System.out.println(str.concat(str2));
    }
}
