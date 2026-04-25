package Recursion;
import java.util.*;

public class onetoNbyglobalvariable {
    static int n;
    static void main() {
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
        print(1);


    }
    public static void print(int x){
        if(x>n) return;
        System.out.println(x);
        print(x+1);
    }
}
