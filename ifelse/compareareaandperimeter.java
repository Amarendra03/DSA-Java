package ifelse;
import java.util.*;

public class compareareaandperimeter {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int length=sc.nextInt();
        int breadth=sc.nextInt();
        int area= length*breadth;
        int perimeter= 2 *(length + breadth);
        if(area > perimeter){
            System.out.println("area is greater");
        }else{
            System.out.println("perimeter is greater");
        }

    }
}
