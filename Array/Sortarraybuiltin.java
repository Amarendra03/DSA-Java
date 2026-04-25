package Array;
import java.util.*;

public class Sortarraybuiltin {
    static void main() {
        //sort -ascending order
        int[] arr={3,1,4,5,6,7,8,9};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[] arr){
        for(int i =1;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
