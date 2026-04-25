package loops;
import java.util.*;

public class Gpton {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n =sc.nextInt();
        int a=1,r=2;
        for(int i =1;i<=n;i++){
            System.out.print(a+" ");
            a*=r;
        }
    }
}
