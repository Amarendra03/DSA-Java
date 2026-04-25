package Recursion;

public class OnetoNglobalvariable {
    static int n=10;

    static void main() {
        print(1);
    }
    public static void print(int x){
        if(x>n) return;
        System.out.println(x);
        print(x+1);
    }
}
