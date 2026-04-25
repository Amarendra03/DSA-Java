package Strings;

public class Builtinmethods {
    static void main() {
        String s= "harshita ";
        s.toUpperCase();
        System.out.println(s);
        System.out.println(s.indexOf('a'));
        System.out.println(s.toUpperCase());
        System.out.println(s.lastIndexOf('y')); //agr ye string me nhi hoga to (-1) result dega
        System.out.println(s.toLowerCase());
        System.out.println(s.contains("harsh"));
        if(s.contains("arsh"))
            System.out.println("happy");
        System.out.println(s.startsWith("har"));
        System.out.println(s.endsWith("hita"));

        String str = "7567854";  //string to integer
        int n =Integer.parseInt(str);
        System.out.println(n+1);

    }
}
