package Recursion;
import  java.util.*;


public class PowerLineaar2 {
    static void main() {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter base :");
        int a=sc.nextInt();
        System.out.print("Enter exponent :");
        int b=sc.nextInt();
        System.out.println(a+"raised to the power "+b+" is "+pow(a,b));
    }
    public static int pow(int a ,int b){
        if(b==0) return 1;
        return a*pow(a,b-1);
    }
}
