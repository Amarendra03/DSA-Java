package ifelse;
import java.net.StandardSocketOptions;
import java.util.*;

public class divisibleby5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int n =sc.nextInt();
        if(n%5 == 0){
            System.out.println("Divisible by 5");
        }else{
            System.out.println("Not divisible by 5");
        }
    }
}
