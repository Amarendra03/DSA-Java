package Recursion;
import java.util.*;

public class PowerLinear {   //by builtin function
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter base :");
        int a =sc.nextInt();
        System.out.print("enter exponent");
        int b=sc.nextInt();
        System.out.println(a+"raised to the power "+b+"is "+Math.pow(a,b));
    }
}
