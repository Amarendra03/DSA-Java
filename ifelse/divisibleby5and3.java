package ifelse;
import java.util.*;

public class divisibleby5and3 {
    static void main() {
        System.out.println("enter number:");
        Scanner sc= new Scanner(System.in);
        int n =sc.nextInt();
        if(n %5 ==0 || n%3==0){
            System.out.println("divisible by 5 and 3");
        }else{
            System.out.println("not divisible by 5 and 3");
        }
    }
}
