package Strings;

public class InterningNew {
    static void main() {
        String s="raghav";
        s="madhav"; //interning of string
        s+= "garg";
        String a = new String("guddu");  // by using new keyword we create new string
        System.out.println(a);

        System.out.println(s);

    }
}
