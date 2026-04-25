package ifelse;
import java.util.*;


public class SPandCP {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter cp:");
        double cp = sc.nextDouble();
        System.out.print("Enter sp:");
        double sp=sc.nextDouble();
        double profit=sp-cp;
        double loss=cp-sp;
        if(sp>cp){
            System.out.print("profit : "+(profit/cp)*100);
        }if(cp>sp){
            System.out.print("loss : "+(loss/cp)*100);
        }if(sp==cp){
            System.out.print("no profit no loss");
        }
    }
}
