package Strings;

public class PassingStringmethods {
    public static void change(String x){ //passbyvalue ho rha h yha
       x="utkarsh";
    }
    static void main() {
        String x="raghav";
        System.out.println(x);
        change(x);
        System.out.println(x);
//        int x =120;
//        change(x);
//        System.out.println(x);

    }
}
