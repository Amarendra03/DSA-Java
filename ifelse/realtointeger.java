package ifelse;
import java.util.*;

public class realtointeger {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        double n = sc.nextDouble();
        int x = (int)n;
        if(n-x > 0){
            System.out.println("Not an integer");
        }else{
            System.out.println("is an integer");
        }


    }
}
