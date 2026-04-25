package ifelse;
import java.util.*;

public class adultcheck {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter age :");
        int age=sc.nextInt();
        if(age>=18 ){
            System.out.println("adult");
        } else if (age>=13 && age <18) {
            System.out.println("teenager");
        }else{
            System.out.println("child");
        }
    }
}
