package Pattern_Printing;
import java.util.*;

public class starsquare {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int row =sc.nextInt();
        for (int i = 1; i<= row; i++) {
            for(int j=1;j<=row;j++){
                System.out.print(" * ");

            }
            System.out.println();

        }
    }
}
