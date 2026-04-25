package ifelse;
import java.util.*;

public class magnitude69 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
//        if(n<0){  //method 1
//            System.out.println(-n+"less than 69");
//        }else if(n<69){
//            System.out.println(n+"less than 69");
//        }
        if(Math.abs(n)<69){   //method2
            System.out.println("magnitude less than 69");

        }
        else{
            System.out.println("magnitude is not less than 69");
        }


    }
}
