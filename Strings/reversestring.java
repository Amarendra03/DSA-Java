package Strings;

public class reversestring {
    static void main() {
        String s="Aditya";
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        s = sb.toString();
        System.out.println(s);
    }
}
