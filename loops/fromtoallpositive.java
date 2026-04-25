package loops;
import java.util.*;

public class fromtoallpositive {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n =sc.nextInt();
        for(int i =n;i>=1;i=i-4){
            System.out.println(i+" ");
        }

    }
}
