package Recursion;

public class print1toN {
    static void main() {
        print(1,10);
    }
    public static void print(int x,int n){
        if(x>n) return;
        System.out.println(x);
        print(x+1,10 );

    }
}
