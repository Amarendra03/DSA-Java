package Pattern_Printing;
import java.util.*;

public class starrectangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int row=sc.nextInt();
        int col=sc.nextInt();
        for(int i =1;i<=row;i++){ // kitni line hogi
            for(int j=1;j<=col;j++){ // har line me kitna print hoga
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
