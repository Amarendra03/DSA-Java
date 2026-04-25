package Array;

public class productofarray {
    static void main() {
        int[] arr = {-6 ,8,14,-2,23,47,-7};
        int product = 1;
        for(int i =1;i<arr.length;i++){
            product *=arr[i];
        }
        System.out.println("product of array :"+product );
    }
}
