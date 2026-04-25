package Strings;

import java.util.ArrayList;

public class Stringbuilders {
    static void main() {
       // ArrayList<Character> str = new ArrayList<>();
        //str.add('a');
        //str.set(0,'r');
        StringBuilder s1 =new StringBuilder("raghav");
        StringBuilder s =new StringBuilder(6);
        System.out.println(s.length()+"  "+s.capacity());
        System.out.println(s);
        s.append("garg");
        System.out.println(s);
        s.setCharAt(1,'u');
        System.out.println(s);
        String g=s.toString();
        System.out.println(g);
    }
}
