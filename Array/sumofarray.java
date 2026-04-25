package Array;
public class sumofarray {
    static void main() {
        int[] arr={1,2,3,4,5,};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum +=arr[i];
        }
        System.out.print("sum of array :"+sum);
    }
}
