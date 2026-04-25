package loops;
import java.util.*;

public class APterms {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n =sc.nextInt();
//        for(int i=2;i<=3*n-1;i+=3){
//         System.out.print(i+" ");
       // new formulae for finding ap terms:
        int a=2,d=3;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            a+=d;


         }
    }
}