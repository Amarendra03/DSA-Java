package Methods;
import java.util.*;

public class swap {
    public static void swwap(int a ,int b){
        int temp=a;
        a=b;
        b=temp;

    }
    static void main() {
        Scanner sc =new Scanner(System.in);
        int a=sc.nextInt();
        int b =sc.nextInt();
       // int a=10,b=20;
       // System.out.println(a+" "+b);
//        int temp=a;
//        a=b;
//        b=temp;
        System.out.println(a+" "+b);
        swwap(a,b);
    }
}
