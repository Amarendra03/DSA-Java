package Recursion;

import java.util.*;

public class Linear3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter base");
        int a=sc.nextInt();
        System.out.print("Enter exponent");
        int b=sc.nextInt();
        System.out.print(a+"raised to power "+b+"is"+pow(a,b));
    }
    public static int pow(int a,int b){
        if(b==0) return 1;
        int call=pow(a,b/2);
        if(b%2==0) return call*call;
        else return a*call*call;
    }
}
