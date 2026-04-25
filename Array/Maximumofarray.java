package Array;

public class Maximumofarray {
    static void main() {
        int[] arr={1,2,3,4,5,67,78,98};
//        int max=arr[0];
          int max=Integer.MIN_VALUE; //ye ar upr wala dono me se koi use kriyea answer same aayega
        for(int i =0;i<arr.length;i++){
            if(arr[i]>max) max=arr[i];
        }
        System.out.println(max);
    }
}
