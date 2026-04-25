package loops;
import java.util.*;

public class compositenumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number : ");
        int n =sc.nextInt();

        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                System.out.println("Composite number");
                break;
            }
        }
    }
}
